
/*
 * Class BackendTest digunakan untuk menguji koneksi
 * aplikasi LUDESIIN dengan database MySQL.
 */
package project.ludesiin.test;

// Mengimpor Connection untuk menampung objek koneksi database.
import java.sql.Connection;

// Mengimpor class DatabaseConnection dari package database.
import project.ludesiin.database.DatabaseConnection;

// Class untuk menjalankan pengujian backend.
public class BackendTest {

    // Method main merupakan titik awal eksekusi program Java.
    public static void main(String[] args) {

        // Memanggil method getConnection() untuk menghubungkan Java
        // dengan database MySQL.
        Connection connection = DatabaseConnection.getConnection();

        // Memeriksa apakah objek koneksi berhasil diperoleh.
        if (connection != null) {

            // Menampilkan pesan bahwa pengujian berhasil.
            System.out.println("Pengujian backend berhasil!");

            try {

                // Menutup koneksi database setelah selesai digunakan.
                connection.close();

                // Menampilkan informasi bahwa koneksi sudah ditutup.
                System.out.println("Koneksi database ditutup.");

            } catch (Exception e) {

                // Menampilkan pesan apabila proses penutupan gagal.
                System.out.println("Gagal menutup koneksi: " + e.getMessage());
            }

        } else {

            // Menampilkan pesan apabila koneksi database gagal.
            System.out.println("Pengujian backend gagal!");
        }
    }
}
