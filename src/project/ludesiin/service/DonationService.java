package project.ludesiin.service;

// Menghubungkan Java dengan database MySQL.
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

// Mengelola tanggal dari Java.
import java.sql.Date;
import java.time.LocalDate;

// ArrayList tidak digunakan karena proyek UAS
// mengharuskan implementasi struktur data sendiri.
// Mengimpor model Donation.
import project.ludesiin.model.Donation;

// Mengimpor koneksi database.
import project.ludesiin.database.DatabaseConnection;

// ==========================================================
// CLASS DONATIONSERVICE
// ==========================================================
// Class ini bertanggung jawab mengelola data donasi
// pada tabel donations di database LUDESIIN.
//
// Service merupakan bagian yang menghubungkan
// model dengan database dan menjalankan logika aplikasi.
public class DonationService {

    // ======================================================
    // 1. METHOD TAMBAH DONASI
    // ======================================================
    // Method boolean berarti hasilnya berupa true atau false.
    //
    // true  = donasi berhasil ditambahkan.
    // false = donasi gagal ditambahkan.
    //
    // Parameter Donation berisi objek donasi yang akan
    // disimpan ke database.
    public boolean tambahDonasi(Donation donation) {

        // Perintah SQL untuk memasukkan data donasi.
        // Tanda ? merupakan placeholder yang akan diisi
        // menggunakan PreparedStatement.
        String sql = "INSERT INTO donations "
                + "(owner_id, donation_code, food_name, "
                + "quantity, expiry_date, status, category) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        // try-with-resources otomatis menutup koneksi
        // dan PreparedStatement setelah selesai digunakan.
        try (Connection connection = DatabaseConnection.getConnection()) {

            // Memastikan koneksi database berhasil.
            if (connection == null) {
                return false;
            }

            // Membuat PreparedStatement berdasarkan SQL.
            try (PreparedStatement statement
                    = connection.prepareStatement(sql)) {

                // Mengisi placeholder pertama dengan ID pemilik.
                statement.setInt(1, donation.getOwnerId());

                // Mengisi placeholder kedua dengan kode donasi.
                statement.setString(2, donation.getDonationCode());

                // Mengisi placeholder ketiga dengan nama makanan.
                statement.setString(3, donation.getFoodName());

                // Mengisi placeholder keempat dengan jumlah makanan.
                statement.setInt(4, donation.getQuantity());

                // Mengubah LocalDate menjadi java.sql.Date
                // agar dapat disimpan ke kolom DATE MySQL.
                statement.setDate(5,
                        Date.valueOf(donation.getExpiryDate()));

                // Mengisi placeholder keenam dengan status.
                statement.setString(6, donation.getStatus());

                statement.setString(7, donation.getCategory());

                // executeUpdate menjalankan INSERT.
                // Hasilnya berupa jumlah baris yang berhasil ditambahkan.
                int hasil = statement.executeUpdate();

                // Jika jumlah baris lebih dari nol,
                // berarti data berhasil ditambahkan.
                return hasil > 0;
            }

        } catch (SQLException e) {

            // Menampilkan pesan jika terjadi kesalahan SQL.
            System.out.println("Gagal menambahkan donasi!");
            System.out.println(e.getMessage());

            return false;
        }
    }

    // ======================================================
    // 2. METHOD TAMPILKAN SELURUH DONASI
    // ======================================================
    // Method ini mengambil seluruh data donasi
    // dari tabel donations.
    //
    // Untuk sementara hasilnya ditampilkan ke console.
    // Nanti kita akan menghubungkannya dengan struktur
    // data Linked List buatan sendiri.
    public void tampilkanSemuaDonasi() {

        // SQL untuk mengambil seluruh data donasi.
        String sql = "SELECT * FROM donations";

        // Membuka koneksi database.
        try (Connection connection = DatabaseConnection.getConnection()) {

            if (connection == null) {
                return;
            }

            // Menyiapkan perintah SQL.
            try (PreparedStatement statement
                    = connection.prepareStatement(sql); // executeQuery digunakan untuk menjalankan SELECT.
                    // ResultSet menyimpan hasil data yang diperoleh.
                     ResultSet result = statement.executeQuery()) {

                System.out.println("\n===== DAFTAR DONASI =====");

                // hasNext belum digunakan di sini.
                // ResultSet menggunakan next() untuk berpindah baris.
                while (result.next()) {

                    // Mengambil setiap kolom berdasarkan nama kolom.
                    int id = result.getInt("id");
                    int ownerId = result.getInt("owner_id");
                    String code = result.getString("donation_code");
                    String food = result.getString("food_name");
                    int quantity = result.getInt("quantity");

                    // Mengubah java.sql.Date menjadi LocalDate.
                    LocalDate expiry = result.getDate("expiry_date")
                            .toLocalDate();

                    String status = result.getString("status");

                    // Membuat objek Donation dari data database.
                    Donation donation = new Donation(
                            id,
                            ownerId,
                            code,
                            food,
                            quantity,
                            expiry,
                            status
                    );

                    // Menampilkan informasi objek.
                    donation.tampilkanInfo();

                    System.out.println("-------------------------");
                }
            }

        } catch (SQLException e) {

            System.out.println("Gagal mengambil data donasi!");
            System.out.println(e.getMessage());
        }
    }

    // ======================================================
    // 3. METHOD CARI DONASI BERDASARKAN ID
    // ======================================================
    // Parameter int id adalah ID donasi yang ingin dicari.
    //
    // Return Donation berarti method mengembalikan objek
    // Donation jika data ditemukan.
    //
    // Jika tidak ditemukan, method mengembalikan null.
    public Donation cariDonasiById(int id) {

        String sql = "SELECT * FROM donations WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection()) {

            if (connection == null) {
                return null;
            }

            try (PreparedStatement statement
                    = connection.prepareStatement(sql)) {

                // Mengisi placeholder dengan ID yang dicari.
                statement.setInt(1, id);

                // Menjalankan SELECT.
                try (ResultSet result = statement.executeQuery()) {

                    // Memeriksa apakah data ditemukan.
                    if (result.next()) {

                        // Mengambil data dari database.
                        return new Donation(
                                result.getInt("id"),
                                result.getInt("owner_id"),
                                result.getString("donation_code"),
                                result.getString("food_name"),
                                result.getInt("quantity"),
                                result.getDate("expiry_date").toLocalDate(),
                                result.getString("status")
                        );
                    }
                }
            }

        } catch (SQLException e) {

            System.out.println("Gagal mencari donasi!");
            System.out.println(e.getMessage());
        }

        // null berarti tidak ada objek Donation yang ditemukan.
        return null;
    }

    // ======================================================
    // 4. METHOD UBAH DONASI
    // ======================================================
    // Method ini mengubah nama makanan, jumlah,
    // tanggal kedaluwarsa, dan status donasi.
    //
    // ID donasi digunakan sebagai identitas data
    // yang akan diperbarui.
    public boolean ubahDonasi(Donation donation) {

        String sql = "UPDATE donations SET "
                + "food_name = ?, quantity = ?, "
                + "expiry_date = ?, status = ?, category = ? "
                + "WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection()) {

            if (connection == null) {
                return false;
            }

            try (PreparedStatement statement
                    = connection.prepareStatement(sql)) {

                statement.setString(1, donation.getFoodName());
                statement.setInt(2, donation.getQuantity());

                statement.setDate(3,
                        Date.valueOf(donation.getExpiryDate()));

                statement.setString(4, donation.getStatus());

                // ID menentukan baris yang akan diperbarui.
                statement.setString(5, donation.getCategory());
                statement.setInt(6, donation.getId());
                // Menjalankan UPDATE.
                int hasil = statement.executeUpdate();

                return hasil > 0;
            }

        } catch (SQLException e) {

            System.out.println("Gagal mengubah donasi!");
            System.out.println(e.getMessage());

            return false;
        }
    }

    // ======================================================
    // 5. METHOD HAPUS DONASI
    // ======================================================
    // Menghapus donasi berdasarkan ID.
    //
    // Data hanya dapat dihapus jika tidak terhalang
    // oleh relasi foreign key pada tabel requests.
    public boolean hapusDonasi(int id) {

        String sql = "DELETE FROM donations WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection()) {

            if (connection == null) {
                return false;
            }

            try (PreparedStatement statement
                    = connection.prepareStatement(sql)) {

                // Mengisi ID donasi yang ingin dihapus.
                statement.setInt(1, id);

                // Menjalankan DELETE.
                int hasil = statement.executeUpdate();

                return hasil > 0;
            }

        } catch (SQLException e) {

            System.out.println("Gagal menghapus donasi!");
            System.out.println(e.getMessage());

            return false;
        }
    }

    public boolean ubahStatus(int id, String statusBaru) {

        String sql = "UPDATE donations SET status = ? WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection()) {

            if (connection == null) {
                return false;
            }

            try (PreparedStatement statement
                    = connection.prepareStatement(sql)) {

                statement.setString(1, statusBaru);
                statement.setInt(2, id);

                return statement.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengubah status donasi!");
            System.out.println(e.getMessage());
            return false;
        }
    }
}
