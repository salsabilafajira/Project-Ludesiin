
/*
 * Class DatabaseConnection digunakan untuk menghubungkan
 * aplikasi LUDESIIN dengan database MySQL melalui JDBC.
 */
package project.ludesiin.database;

// Mengimpor Connection untuk merepresentasikan koneksi database.
import java.sql.Connection;

// Mengimpor DriverManager untuk membuat koneksi ke database.
import java.sql.DriverManager;

// Mengimpor SQLException untuk menangani kesalahan SQL.
import java.sql.SQLException;

// Class untuk mengatur koneksi aplikasi ke database.
public class DatabaseConnection {

    // URL berisi alamat server MySQL, port, dan nama database.
    private static final String URL =
            "jdbc:mysql://localhost:3306/ludesiiin";

    // Username MySQL XAMPP.
    private static final String USER = "root";

    // Password MySQL XAMPP.
    // Kosong jika belum pernah mengatur password.
    private static final String PASSWORD = "";

    // Method static agar dapat dipanggil tanpa membuat objek class.
    // Method ini mengembalikan objek Connection.
    public static Connection getConnection() {

        try {
            // Membuat koneksi menggunakan URL, username, dan password.
            Connection connection =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            // Menampilkan pesan ketika koneksi berhasil.
            System.out.println("Koneksi database LUDESIIN berhasil!");

            // Mengembalikan objek koneksi kepada pemanggil.
            return connection;

        } catch (SQLException e) {

            // Menampilkan pesan ketika koneksi gagal.
            System.out.println("Koneksi database gagal!");

            // Menampilkan detail kesalahan.
            System.out.println(e.getMessage());

            // Mengembalikan null karena koneksi gagal.
            return null;
        }
    }
}
