
package project.ludesiin.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import project.ludesiin.database.DatabaseConnection;
import project.ludesiin.model.Donation;

import project.ludesiin.structures.DonationLinkedList;
import project.ludesiin.structures.DonationHashTable;
import project.ludesiin.structures.DonationBST;

// Class ini bertugas menghubungkan database MySQL dengan struktur data donasi.
// Data dari MySQL akan dimasukkan ke Linked List, Hash Table, dan BST.
public class DonationStructureService {

    // Object Linked List untuk menyimpan daftar seluruh donasi.
    private DonationLinkedList linkedList;

    // Object Hash Table untuk pencarian berdasarkan kode donasi.
    private DonationHashTable hashTable;

    // Object BST untuk mengurutkan donasi berdasarkan tanggal kedaluwarsa.
    private DonationBST bst;

    // Constructor untuk membuat ketiga struktur data.
    public DonationStructureService() {
        linkedList = new DonationLinkedList();
        hashTable = new DonationHashTable();
        bst = new DonationBST();
    }

    // Method untuk mengambil data donasi dari database.
    public boolean muatDataDonasi() {

        // Query SQL untuk mengambil seluruh kolom yang dibutuhkan.
        String sql = "SELECT id, owner_id, donation_code, food_name, "
                + "quantity, expiry_date, status FROM donations";

        // Membuka koneksi database menggunakan class DatabaseConnection.
        try (Connection connection = DatabaseConnection.getConnection()) {

            // Jika koneksi gagal, proses tidak dapat dilanjutkan.
            if (connection == null) {
                System.out.println("Gagal memuat data: koneksi database tidak tersedia!");
                return false;
            }

            // Membuat ulang struktur agar pemanggilan ulang tidak menggandakan data lama.
            linkedList = new DonationLinkedList();
            hashTable = new DonationHashTable();
            bst = new DonationBST();

            // Menyiapkan perintah SQL.
            try (PreparedStatement statement = connection.prepareStatement(sql);
                 ResultSet result = statement.executeQuery()) {

                // Menghitung jumlah data yang berhasil dimuat.
                int jumlahData = 0;

                // Membaca hasil query satu per satu.
                while (result.next()) {

                    // Mengambil tanggal kedaluwarsa dari database.
                    // SQL Date diubah menjadi LocalDate milik Java.
                    java.sql.Date tanggalSQL = result.getDate("expiry_date");

                    // Membuat object Donation dari satu baris database.
                    Donation donation = new Donation(
                            result.getInt("id"),
                            result.getInt("owner_id"),
                            result.getString("donation_code"),
                            result.getString("food_name"),
                            result.getInt("quantity"),
                            tanggalSQL.toLocalDate(),
                            result.getString("status")
                    );

                    // Memasukkan object Donation ke Linked List.
                    linkedList.tambah(donation);

                    // Memasukkan object Donation ke Hash Table.
                    hashTable.tambah(donation);

                    // Memasukkan object Donation ke BST.
                    bst.tambah(donation);

                    // Menambah penghitung data.
                    jumlahData++;
                }

                System.out.println("==================================");
                System.out.println("INTEGRASI DATABASE BERHASIL!");
                System.out.println("Jumlah donasi dimuat: " + jumlahData);
                System.out.println("==================================");

                return true;
            }

        } catch (SQLException e) {

            // Menampilkan pesan apabila terjadi kesalahan SQL.
            System.out.println("Gagal memuat data donasi!");
            System.out.println(e.getMessage());

            return false;
        }
    }

    // Getter untuk mendapatkan object Linked List.
    public DonationLinkedList getLinkedList() {
        return linkedList;
    }

    // Getter untuk mendapatkan object Hash Table.
    public DonationHashTable getHashTable() {
        return hashTable;
    }

    // Getter untuk mendapatkan object BST.
    public DonationBST getBST() {
        return bst;
    }
}
