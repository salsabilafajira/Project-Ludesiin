package project.ludesiin.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import project.ludesiin.database.DatabaseConnection;
import project.ludesiin.model.Donation;
import project.ludesiin.model.History;
import project.ludesiin.structures.ActivityStack;
import project.ludesiin.structures.DonationBST;
import project.ludesiin.structures.DonationHashTable;
import project.ludesiin.structures.DonationLinkedList;

// Menghubungkan MySQL dengan Linked List, Hash Table, BST, dan Stack.
// Dibuat satu objek bersama (singleton) agar semua halaman memakai data yang sama.
public class DonationStructureService {

    private static DonationStructureService instance;

    public static DonationStructureService getInstance() {
        if (instance == null) {
            instance = new DonationStructureService();
        }
        return instance;
    }

    private DonationLinkedList linkedList;
    private DonationHashTable hashTable;
    private DonationBST bst;
    private ActivityStack activityStack;
    private final DonationService donationService = new DonationService();

    public DonationStructureService() {
        linkedList = new DonationLinkedList();
        hashTable = new DonationHashTable();
        bst = new DonationBST();
        activityStack = new ActivityStack();
    }

    // ==================== MEMUAT DONASI DARI DATABASE ====================
    // Donasi berstatus CANCELLED tidak dimuat (sudah "dihapus" oleh pemilik).
    public boolean muatDataDonasi() {

        String sql = "SELECT id, owner_id, donation_code, food_name, quantity, "
                + "expiry_date, status, created_at, category FROM donations "
                + "WHERE status IS NULL OR status <> 'CANCELLED'";

        try (Connection connection = DatabaseConnection.getConnection()) {

            if (connection == null) {
                System.out.println("Gagal memuat data: koneksi database tidak tersedia!");
                return false;
            }

            // Struktur dibuat ulang supaya tidak menggandakan data lama.
            linkedList = new DonationLinkedList();
            hashTable = new DonationHashTable();
            bst = new DonationBST();

            try (PreparedStatement statement = connection.prepareStatement(sql);
                 ResultSet result = statement.executeQuery()) {

                int jumlahData = 0;

                while (result.next()) {
                    Donation donation = new Donation(
                            result.getInt("id"),
                            result.getInt("owner_id"),
                            result.getString("donation_code"),
                            result.getString("food_name"),
                            result.getInt("quantity"),
                            result.getDate("expiry_date").toLocalDate(),
                            result.getString("status")
                    );

                    String kategori = result.getString("category");
                    donation.setCategory(kategori == null ? "-" : kategori);

                    String dibuat = result.getString("created_at");
                    if (dibuat != null && dibuat.length() >= 16) {
                        dibuat = dibuat.substring(0, 16); // yyyy-MM-dd HH:mm
                    }
                    donation.setCreatedAt(dibuat == null ? "" : dibuat);

                    linkedList.tambah(donation);
                    hashTable.tambah(donation);
                    bst.tambah(donation);
                    jumlahData++;
                }

                System.out.println("INTEGRASI DATABASE BERHASIL! Jumlah donasi dimuat: " + jumlahData);
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Gagal memuat data donasi!");
            System.out.println(e.getMessage());
            return false;
        }
    }

    // ==================== UPDATE DONASI ====================
    // 1) UPDATE database, 2) sinkronkan Linked List, Hash Table, dan BST.
    // BST: hapus node lama dulu (urutan ditentukan tanggal expired), lalu tambah lagi.
    public boolean ubahDonasi(int id, String nama, int jumlah,
            LocalDate expired, String kategori, int userId) {

        Donation lama = cariById(id);
        if (lama == null) {
            return false;
        }

        Donation baru = new Donation(lama.getId(), lama.getOwnerId(),
                lama.getDonationCode(), nama, jumlah, expired, lama.getStatus());
        baru.setCategory(kategori);
        baru.setCreatedAt(lama.getCreatedAt());

        if (!donationService.ubahDonasi(baru)) {
            return false;
        }

        bst.hapusById(id);
        linkedList.ubah(lama.getDonationCode(), baru);
        hashTable.ubah(lama.getDonationCode(), baru);
        bst.tambah(baru);

        catatAktivitas(userId, "Mengubah donasi " + nama
                + " dengan kode " + lama.getDonationCode());
        return true;
    }

    // ==================== DELETE (SOFT DELETE) ====================
    // Status diubah ke CANCELLED di database, lalu dihapus dari ketiga struktur.
    public boolean batalkanDonasi(int id, int userId) {

        Donation d = cariById(id);
        if (d == null) {
            return false;
        }

        if (!donationService.ubahStatus(id, "CANCELLED")) {
            return false;
        }

        linkedList.hapus(d.getDonationCode());
        hashTable.hapus(d.getDonationCode());
        bst.hapusById(id);

        catatAktivitas(userId, "Membatalkan donasi " + d.getFoodName()
                + " dengan kode " + d.getDonationCode());
        return true;
    }

    // Mencari donasi berdasarkan ID dengan menelusuri Linked List.
    public Donation cariById(int id) {
        for (Donation d : linkedList.keList()) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }

    // ==================== ACTIVITY STACK + TABEL HISTORY ====================
    // Menyimpan aktivitas ke tabel history dan push ke ActivityStack.
    public boolean catatAktivitas(int userId, String aktivitas) {

        String sql = "INSERT INTO history (user_id, activity, activity_date) "
                + "VALUES (?, ?, NOW())";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, aktivitas);

            if (ps.executeUpdate() > 0) {
                String waktu = LocalDateTime.now()
                        .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
                activityStack.push(new History(0, userId, aktivitas, waktu));
                return true;
            }
            return false;

        } catch (SQLException e) {
            System.out.println("Gagal menyimpan riwayat: " + e.getMessage());
            return false;
        }
    }

    // Mengisi Stack dari tabel history (dipanggil saat login).
    // Diurutkan lama ke baru supaya aktivitas terbaru berada di puncak Stack.
    public void muatAktivitas(int userId) {

        activityStack = new ActivityStack();

        String sql = "SELECT id, user_id, activity, activity_date FROM history "
                + "WHERE user_id = ? ORDER BY activity_date ASC, id ASC";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    activityStack.push(new History(
                            rs.getInt("id"),
                            rs.getInt("user_id"),
                            rs.getString("activity"),
                            rs.getString("activity_date")
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal memuat aktivitas: " + e.getMessage());
        }
    }

    public DonationLinkedList getLinkedList() { return linkedList; }
    public DonationHashTable getHashTable() { return hashTable; }
    public DonationBST getBST() { return bst; }
    public ActivityStack getActivityStack() { return activityStack; }
}