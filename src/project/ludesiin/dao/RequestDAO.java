package project.ludesiin.dao;
// ==========================================================
// CLASS REQUEST DAO
// ==========================================================
//
// Class RequestDAO merupakan class yang bertugas mengelola
// komunikasi antara aplikasi LUDESIIN dengan database MySQL,
// khususnya untuk data permintaan makanan (request).
//
// DAO merupakan singkatan dari Data Access Object.
//
// DAO digunakan untuk memisahkan proses pengolahan database
// dari bagian tampilan aplikasi (GUI).
//
// Artinya:
// - C__NotifikasiPemilik bertugas menampilkan tampilan.
// - RequestDAO bertugas mengambil dan mengubah data database.
// - Request bertugas merepresentasikan satu objek permintaan.
//
// Dengan pemisahan tersebut, kode program menjadi lebih
// terstruktur, mudah dibaca, dan mudah dikembangkan.

// ==========================================================
// 1. IMPORT PACKAGE DAN LIBRARY
// ==========================================================
// Mengimpor class DatabaseConnection dari package database.
//
// Class DatabaseConnection merupakan class yang sebelumnya
// sudah dibuat untuk menghubungkan Java dengan MySQL.
//
// Method getConnection() digunakan untuk memperoleh
// koneksi database yang dapat digunakan oleh RequestDAO.
import project.ludesiin.database.DatabaseConnection;

// ==========================================================
// IMPORT LIBRARY JAVA
// ==========================================================
// Mengimpor class Request dari package model.
//
// Class Request merupakan blueprint atau cetakan objek
// yang digunakan untuk merepresentasikan data permintaan.
//
// Data hasil query SQL nantinya akan dimasukkan ke dalam
// objek Request agar mudah diolah oleh aplikasi.
import project.ludesiin.model.Request;

// Mengimpor Connection dari library java.sql.
//
// Connection merupakan tipe data berbentuk objek yang
// merepresentasikan hubungan aktif antara Java dan database.
//
// Melalui Connection, aplikasi dapat menjalankan perintah SQL.
import java.sql.Connection;

// Mengimpor PreparedStatement dari library java.sql.
//
// PreparedStatement digunakan untuk menjalankan perintah SQL
// yang memiliki parameter atau tanda tanya (?).
//
// Contohnya:
// WHERE d.id_owner = ?
//
// PreparedStatement lebih aman dibandingkan menyusun query
// menggunakan penggabungan teks secara langsung karena
// membantu mencegah SQL Injection.
import java.sql.PreparedStatement;

// Mengimpor ResultSet dari library java.sql.
//
// ResultSet digunakan untuk menampung hasil dari query SELECT.
//
// Data hasil query dapat dibaca menggunakan method next()
// dan diambil berdasarkan nama kolom atau indeks kolom.
import java.sql.ResultSet;

// Mengimpor SQLException dari library java.sql.
//
// SQLException digunakan untuk menangani kesalahan
// yang terjadi ketika aplikasi menjalankan perintah SQL.
//
// Contohnya:
// - Nama tabel tidak ditemukan.
// - Nama kolom salah.
// - Koneksi database mengalami masalah.
import java.sql.SQLException;

// Mengimpor ArrayList dari library java.util.
//
// ArrayList merupakan struktur data berbasis array dinamis.
//
// ArrayList dapat menyimpan banyak objek Request
// dan ukurannya dapat bertambah sesuai jumlah data.
//
// Struktur ini digunakan untuk menampung hasil query
// sebelum dikirimkan ke bagian tampilan aplikasi.
import java.util.ArrayList;

// Mengimpor interface List dari library java.util.
//
// List merupakan interface yang mendefinisikan kumpulan data.
//
// Kita menggunakan List sebagai tipe data kembalian method
// agar program tidak bergantung langsung pada implementasi
// ArrayList tertentu.
import java.util.List;

// ==========================================================
// 2. DEKLARASI CLASS
// ==========================================================
// Keyword public berarti class dapat diakses oleh class lain
// selama berada dalam jangkauan package yang diizinkan.
//
// Keyword class digunakan untuk mendefinisikan sebuah class.
//
// RequestDAO adalah nama class yang menjadi tempat
// penyimpanan method untuk mengelola data request.
//
// Class ini tidak membutuhkan atribut objek khusus
// karena proses database dilakukan melalui method.
public class RequestDAO {

    // ======================================================
    // 3. CONSTRUCTOR
    // ======================================================
    // Constructor merupakan bagian khusus dari class
    // yang dijalankan ketika objek RequestDAO dibuat.
    //
    // Nama constructor harus sama dengan nama class.
    //
    // Constructor ini tidak memiliki parameter karena
    // RequestDAO tidak membutuhkan data awal untuk dibuat.
    //
    // Contoh pemanggilan:
    // RequestDAO requestDAO = new RequestDAO();
    //
    // Keyword public membuat constructor dapat dipanggil
    // dari class lain, misalnya C__NotifikasiPemilik.
    public RequestDAO() {
        // Constructor belum membutuhkan proses tambahan.
    }

    // ======================================================
    // 4. METHOD MENGAMBIL REQUEST BERDASARKAN OWNER
    // ======================================================
    // Method getRequestsByOwner() digunakan untuk mengambil
    // seluruh permintaan makanan yang ditujukan kepada owner
    // tertentu dari database MySQL.
    //
    // Keyword public:
    // Method dapat dipanggil dari class lain.
    //
    // List<Request>:
    // Menunjukkan bahwa method mengembalikan kumpulan data
    // yang setiap elemennya berupa objek Request.
    //
    // getRequestsByOwner:
    // Merupakan nama method yang menjelaskan fungsinya.
    //
    // Parameter int ownerId:
    // Menyimpan ID owner yang sedang login.
    //
    // Contoh:
    // getRequestsByOwner(1);
    //
    // Artinya mengambil permintaan yang berkaitan dengan
    // owner yang memiliki ID 1.
    public List<Request> getRequestsByOwner(int ownerId) {

        // --------------------------------------------------
        // 4.1 MEMBUAT WADAH PENAMPUNG DATA
        // --------------------------------------------------
        // Variabel requestList bertipe List<Request>.
        //
        // List<Request> berarti kumpulan data yang hanya
        // digunakan untuk menyimpan objek bertipe Request.
        //
        // Keyword new digunakan untuk membuat objek baru.
        //
        // ArrayList<> merupakan implementasi dari interface
        // List yang ukurannya dapat bertambah secara dinamis.
        //
        // Awalnya daftar ini masih kosong.
        //
        // Setiap data hasil query yang berhasil dibaca
        // nantinya akan dimasukkan ke dalam requestList.
        List<Request> requestList = new ArrayList<>();

        // --------------------------------------------------
        // 4.2 MENYUSUN QUERY SQL
        // --------------------------------------------------
        // Variabel sql bertipe String karena berisi
        // perintah SQL dalam bentuk teks.
        //
        // Query menggunakan JOIN untuk menggabungkan
        // informasi dari tiga tabel:
        //
        // 1. request   : menyimpan data permintaan.
        // 2. users     : menyimpan nama recipient.
        // 3. donations : menyimpan nama makanan.
        //
        // Alias:
        // r = request
        // u = users
        // d = donations
        //
        // Alias digunakan agar penulisan query lebih singkat
        // dan nama kolom dari tabel berbeda tidak membingungkan.
        String sql
                = "SELECT r.id, r.donation_id, r.recipient_id, "
                + "r.quantity, r.status, r.created_at, "
                + "u.name AS recipient_name, "
                + "d.food_name "
                + // Mengambil data utama dari tabel request.
                "FROM requests r "
                + // Menghubungkan request dengan users.
                //
                // r.recipient_id merupakan ID pengguna
                // yang mengajukan permintaan.
                //
                // u.id merupakan ID pengguna dalam tabel users.
                //
                // JOIN ini digunakan untuk mendapatkan nama
                // recipient melalui kolom u.name.
                "JOIN users u ON r.recipient_id = u.id "
                + // Menghubungkan request dengan donations.
                //
                // r.donation_id merupakan ID donasi
                // yang diminta oleh recipient.
                //
                // d.id merupakan ID donasi dalam tabel donations.
                //
                // JOIN ini digunakan untuk mendapatkan nama
                // makanan melalui kolom d.food_name.
                "JOIN donations d ON r.donation_id = d.id "
                + // Memfilter data berdasarkan ID owner.
                //
                // d.id_owner merupakan ID pemilik donasi.
                //
                // Tanda tanya (?) merupakan parameter
                // yang nantinya diisi menggunakan setInt().
                //
                // Dengan kondisi ini, owner hanya melihat
                // permintaan yang berkaitan dengan donasinya.
                "WHERE d.owner_id = ? "
                + // Mengurutkan permintaan berdasarkan waktu dibuat.
                //
                // DESC berarti descending atau urutan menurun.
                //
                // Artinya, permintaan terbaru ditampilkan lebih dulu.
                "ORDER BY r.created_at ASC";

        // --------------------------------------------------
        // 4.3 MEMBUAT KONEKSI DAN MENJALANKAN QUERY
        // --------------------------------------------------
        // try-with-resources merupakan mekanisme Java
        // untuk mengelola objek yang harus ditutup setelah dipakai.
        //
        // Connection digunakan untuk menghubungkan aplikasi
        // dengan database MySQL.
        //
        // DatabaseConnection.getConnection() memanggil method
        // static dari class DatabaseConnection.
        //
        // Method static dapat dipanggil menggunakan nama class
        // tanpa harus membuat objek DatabaseConnection terlebih dahulu.
        //
        // PreparedStatement digunakan untuk menyiapkan query SQL
        // dan mengisi parameter yang terdapat pada query.
        //
        // Ketika blok try selesai, Connection dan
        // PreparedStatement akan ditutup secara otomatis.
        try (
                Connection connection
                = DatabaseConnection.getConnection(); PreparedStatement statement
                = connection.prepareStatement(sql)) {

            // ------------------------------------------------
            // 4.4 MENGISI PARAMETER QUERY
            // ------------------------------------------------
            // Method setInt() digunakan untuk mengisi
            // parameter SQL dengan nilai bertipe int.
            //
            // Angka 1 menunjukkan posisi tanda tanya pertama
            // dalam query SQL.
            //
            // ownerId merupakan ID owner yang dikirimkan
            // sebagai parameter saat method dipanggil.
            //
            // Contoh:
            // getRequestsByOwner(3);
            //
            // Maka tanda tanya (?) akan diisi dengan angka 3.
            statement.setInt(1, ownerId);

            // ------------------------------------------------
            // 4.5 MENJALANKAN QUERY SELECT
            // ------------------------------------------------
            // executeQuery() digunakan untuk menjalankan
            // perintah SQL SELECT.
            //
            // Hasil query disimpan dalam objek ResultSet.
            //
            // ResultSet berisi baris-baris data yang diperoleh
            // dari penggabungan tabel request, users, donations.
            //
            // try-with-resources digunakan kembali agar
            // ResultSet ditutup secara otomatis setelah selesai.
            try (ResultSet result = statement.executeQuery()) {

                // --------------------------------------------
                // 4.6 MEMBACA HASIL QUERY
                // --------------------------------------------
                // Method next() digunakan untuk berpindah
                // ke baris berikutnya dalam ResultSet.
                //
                // Nilai true berarti masih terdapat data
                // yang dapat dibaca.
                //
                // Nilai false berarti seluruh data sudah dibaca.
                //
                // Perulangan while digunakan karena jumlah
                // permintaan yang diperoleh tidak selalu sama.
                while (result.next()) {

                    // ----------------------------------------
                    // 4.7 MEMBUAT OBJEK REQUEST
                    // ----------------------------------------
                    // Setiap baris hasil query diubah menjadi
                    // satu objek Request.
                    //
                    // Constructor lengkap pada class Request
                    // menerima delapan parameter.
                    //
                    // result.getInt() digunakan untuk mengambil
                    // data kolom yang bertipe bilangan bulat.
                    //
                    // result.getString() digunakan untuk mengambil
                    // data kolom yang bertipe teks atau tanggal
                    // yang dibaca sebagai String.
                    Request request = new Request(
                            // Mengambil ID permintaan.
                            result.getInt("id"),
                            // Mengambil ID donasi.
                            result.getInt("donation_id"),
                            // Mengambil ID recipient.
                            result.getInt("recipient_id"),
                            // Mengambil jumlah makanan yang diminta.
                            result.getInt("quantity"),
                            // Mengambil status permintaan.
                            result.getString("status"),
                            // Mengambil nama recipient dari tabel users.
                            // Nama ini berasal dari alias recipient_name.
                            result.getString("recipient_name"),
                            // Mengambil nama makanan dari tabel donations.
                            result.getString("food_name"),
                            // Mengambil waktu ketika request dibuat.
                            // Kolom created_at dibaca sebagai String
                            // agar sesuai dengan constructor Request.
                            result.getString("created_at")
                    );

                    // ----------------------------------------
                    // 4.8 MENAMBAHKAN REQUEST KE ARRAYLIST
                    // ----------------------------------------
                    // Method add() digunakan untuk memasukkan
                    // objek Request ke dalam ArrayList.
                    //
                    // Setiap satu baris hasil query akan menjadi
                    // satu objek Request dalam requestList.
                    //
                    // Setelah perulangan selesai, requestList
                    // berisi seluruh permintaan milik owner.
                    requestList.add(request);
                }
            }

            // --------------------------------------------------
            // 4.9 MENANGANI KESALAHAN DATABASE
            // --------------------------------------------------
            // catch dijalankan ketika terjadi kesalahan SQL.
            //
            // Variabel e bertipe SQLException.
            //
            // SQLException merupakan objek yang membawa informasi
            // mengenai kesalahan ketika menjalankan operasi database.
            //
            // e.getMessage() digunakan untuk mengambil pesan kesalahan
            // agar penyebab masalah dapat diketahui.
        } catch (SQLException e) {

            // Menampilkan pesan kesalahan ke Output NetBeans.
            System.out.println(
                    "Gagal mengambil data request: " + e.getMessage()
            );
        }

        // --------------------------------------------------
        // 4.10 MENGEMBALIKAN HASIL
        // --------------------------------------------------
        // Keyword return digunakan untuk mengembalikan
        // nilai dari sebuah method kepada pemanggilnya.
        //
        // Method ini mengembalikan requestList yang berisi
        // seluruh objek Request hasil query.
        //
        // Jika tidak ada data, method mengembalikan
        // ArrayList kosong, bukan null.
        return requestList;
    }

    // ======================================================
    // 5. METHOD MENGUBAH STATUS REQUEST
    // ======================================================
    // Method updateRequestStatus() digunakan untuk mengubah
    // status suatu permintaan makanan di database.
    //
    // Contoh perubahan:
    // waiting   -> approved
    // waiting   -> rejcted
    // approved  -> completed
    //
    // Keyword public berarti method dapat dipanggil
    // dari class lain.
    //
    // Tipe data boolean berarti hasil method hanya
    // memiliki dua kemungkinan:
    //
    // true  = proses perubahan berhasil.
    // false = proses perubahan gagal atau tidak ada data berubah.
    //
    // Parameter:
    // requestId bertipe int untuk menentukan ID permintaan.
    // status bertipe String untuk menentukan status yang baru.
    public boolean updateRequestStatus(int requestId, String status) {

        // --------------------------------------------------
        // 5.1 MENYUSUN QUERY UPDATE
        // --------------------------------------------------
        // Query UPDATE digunakan untuk mengubah data
        // yang sudah tersimpan di dalam tabel request.
        //
        // SET status = ? digunakan untuk mengisi status baru.
        //
        // WHERE id = ? digunakan agar hanya satu permintaan
        // dengan ID yang ditentukan yang diubah.
        //
        // Tanda tanya (?) akan diisi melalui PreparedStatement.
        String sql
                = "UPDATE requests SET status = ? WHERE id = ?";

        // --------------------------------------------------
        // 5.2 MEMBUAT KONEKSI DATABASE
        // --------------------------------------------------
        // Connection digunakan untuk memperoleh koneksi MySQL.
        //
        // PreparedStatement digunakan untuk menyiapkan
        // perintah UPDATE beserta parameternya.
        //
        // Kedua objek akan ditutup otomatis setelah
        // blok try selesai dijalankan.
        try (
                Connection connection
                = DatabaseConnection.getConnection(); PreparedStatement statement
                = connection.prepareStatement(sql)) {

            // ------------------------------------------------
            // 5.3 MENGISI PARAMETER STATUS
            // ------------------------------------------------
            // setString() digunakan untuk mengisi parameter
            // SQL dengan nilai bertipe String.
            //
            // Angka 1 menunjukkan posisi tanda tanya pertama.
            //
            // Nilai status berasal dari parameter method.
            //
            // Contoh:
            // updateRequestStatus(5, "approved");
            //
            // Maka tanda tanya pertama diisi "approved".
            statement.setString(1, status);

            // ------------------------------------------------
            // 5.4 MENGISI PARAMETER ID REQUEST
            // ------------------------------------------------
            // setInt() digunakan untuk mengisi parameter
            // SQL dengan nilai bertipe int.
            //
            // Angka 2 menunjukkan posisi tanda tanya kedua.
            //
            // requestId menentukan data mana yang akan diubah.
            //
            // Contoh:
            // updateRequestStatus(5, "approved");
            //
            // Maka tanda tanya kedua diisi angka 5.
            statement.setInt(2, requestId);

            // ------------------------------------------------
            // 5.5 MENJALANKAN QUERY UPDATE
            // ------------------------------------------------
            // executeUpdate() digunakan untuk menjalankan
            // perintah SQL yang mengubah data.
            //
            // Berbeda dengan executeQuery() yang digunakan
            // untuk mengambil data SELECT.
            //
            // executeUpdate() menghasilkan nilai bertipe int
            // yang menunjukkan jumlah baris yang terpengaruh.
            //
            // Variabel rowsUpdated bertipe int karena
            // jumlah baris yang berubah berupa bilangan bulat.
            int rowsUpdated = statement.executeUpdate();

            // ------------------------------------------------
            // 5.6 MEMERIKSA HASIL UPDATE
            // ------------------------------------------------
            // Operator > digunakan untuk membandingkan nilai.
            //
            // Jika rowsUpdated lebih besar dari 0,
            // berarti terdapat minimal satu baris yang berubah.
            //
            // Hasil perbandingan menghasilkan boolean:
            // true atau false.
            //
            // Nilai tersebut langsung dikembalikan
            // kepada bagian yang memanggil method.
            return rowsUpdated > 0;

            // --------------------------------------------------
            // 5.7 MENANGANI KESALAHAN UPDATE
            // --------------------------------------------------
            // Jika terjadi kesalahan SQL, program masuk
            // ke blok catch untuk menangani kesalahan tersebut.
        } catch (SQLException e) {

            // Menampilkan pesan kesalahan update
            // pada Output NetBeans agar mudah diperiksa.
            System.out.println(
                    "Gagal mengubah status request: " + e.getMessage()
            );

            // Mengembalikan false karena proses update gagal.
            return false;
        }
    }

    // Penerima mengajukan permintaan (status awal WAITING).
    public boolean tambahRequest(int donationId, int recipientId,
            int quantity, String jamAmbil) {

        String sql = "INSERT INTO requests "
                + "(donation_id, recipient_id, quantity, status, pickup_time) "
                + "VALUES (?, ?, ?, 'WAITING', ?)";

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, donationId);
            statement.setInt(2, recipientId);
            statement.setInt(3, quantity);
            statement.setString(4, jamAmbil);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menambahkan request: " + e.getMessage());
            return false;
        }
    }
// ==========================================================
// AKHIR CLASS REQUEST DAO
// ==========================================================
//
// RequestDAO sekarang memiliki dua tanggung jawab utama:
//
// 1. getRequestsByOwner()
//    Mengambil seluruh permintaan makanan milik owner
//    beserta nama recipient dan nama makanan.
//
// 2. updateRequestStatus()
//    Mengubah status permintaan berdasarkan ID request.
//
// Kedua method ini nantinya dipanggil oleh
// C__NotifikasiPemilik untuk menampilkan dan memperbarui
// data permintaan secara langsung melalui database MySQL.
}
