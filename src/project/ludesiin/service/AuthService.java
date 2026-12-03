
package project.ludesiin.service;

// ==========================================================
// IMPORT LIBRARY
// ==========================================================

// Connection digunakan untuk menghubungkan program dengan database.
import java.sql.Connection;

// PreparedStatement digunakan untuk menjalankan SQL dengan parameter.
// Penggunaan parameter membantu mencegah SQL Injection.
import java.sql.PreparedStatement;

// ResultSet digunakan untuk menampung hasil query SELECT.
import java.sql.ResultSet;

// SQLException digunakan untuk menangani kesalahan SQL.
import java.sql.SQLException;

// Mengimpor class DatabaseConnection untuk membuat koneksi MySQL.
import project.ludesiin.database.DatabaseConnection;

// Mengimpor class User sebagai representasi data pengguna.
import project.ludesiin.model.User;

// Library untuk membuat salt acak pada password.
import java.security.SecureRandom;

// Library untuk mengubah byte menjadi format Base64.
import java.util.Base64;

// Library untuk proses hashing password menggunakan PBKDF2.
import javax.crypto.SecretKeyFactory;

// Library untuk menyimpan hasil proses hashing.
import javax.crypto.SecretKey;

// Library untuk mengatur parameter hashing.
import javax.crypto.spec.PBEKeySpec;

// Library untuk menangani kesalahan proses kriptografi.
import java.security.GeneralSecurityException;

// Class AuthService bertugas menangani proses register dan login.
public class AuthService {

    // ======================================================
    // 1. KONSTANTA UNTUK PASSWORD HASHING
    // ======================================================

    // Jumlah pengulangan proses hashing.
    // Semakin tinggi nilainya, semakin mahal proses menebak password.
    private static final int ITERATIONS = 120000;

    // Panjang salt dalam byte.
    // Salt merupakan data acak tambahan untuk setiap password.
    private static final int SALT_LENGTH = 16;

    // Panjang hasil hash dalam bit.
    private static final int KEY_LENGTH = 256;


    // ======================================================
    // 2. METHOD REGISTER
    // ======================================================

    // Method register digunakan untuk mendaftarkan pengguna baru.
    //
    // Parameter:
    // name     = nama pengguna.
    // password = password yang dimasukkan pengguna.
    // role     = OWNER atau RECIPIENT.
    //
    // Return boolean:
    // true  = registrasi berhasil.
    // false = registrasi gagal.

    public boolean register(String name, String password, String role) {

        // Memeriksa agar tidak ada input yang kosong.
        if (name == null || password == null || role == null ||
            name.isBlank() || password.isBlank() || role.isBlank()) {

            System.out.println("Semua data wajib diisi!");
            return false;
        }

        // Menghapus spasi di awal dan akhir nama.
        name = name.trim();

        // Menyeragamkan role menjadi huruf kapital.
        role = role.trim().toUpperCase();

        // Memastikan role hanya OWNER atau RECIPIENT.
        if (!role.equals("OWNER") && !role.equals("RECIPIENT")) {

            System.out.println("Role tidak valid!");
            return false;
        }

        // Memastikan password minimal 8 karakter.
        if (password.length() < 8) {

            System.out.println("Password minimal 8 karakter!");
            return false;
        }

        // Mengubah password asli menjadi password hash.
        String hashedPassword;

        try {

            // Memanggil method hashPassword().
            hashedPassword = hashPassword(password);

        } catch (GeneralSecurityException e) {

            System.out.println("Gagal memproses password!");
            e.printStackTrace();
            return false;
        }

        // Perintah SQL untuk memasukkan data pengguna.
        // Kolom id dan created_at tidak perlu diisi karena
        // database mengaturnya secara otomatis.
        String sql = "INSERT INTO users "
                + "(name, password, role) "
                + "VALUES (?, ?, ?)";

        // try-with-resources akan menutup koneksi dan statement
        // secara otomatis setelah proses selesai.
        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            // Memeriksa apakah koneksi berhasil dibuat.
            if (connection == null) {
                return false;
            }

            // Membuat PreparedStatement berdasarkan perintah SQL.
            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                // Mengisi parameter pertama dengan nama.
                statement.setString(1, name);

                // Mengisi parameter kedua dengan password hash.
                statement.setString(2, hashedPassword);

                // Mengisi parameter ketiga dengan role.
                statement.setString(3, role);

                // Menjalankan perintah INSERT ke database.
                int result = statement.executeUpdate();

                // Jika satu baris berhasil ditambahkan.
                if (result > 0) {

                    System.out.println("Registrasi berhasil!");
                    return true;
                }
            }

        } catch (SQLException e) {

            // Error code 1062 pada MySQL berarti data duplikat.
            // Contohnya nama pengguna yang sudah digunakan.
            if (e.getErrorCode() == 1062) {

                System.out.println("Nama sudah terdaftar!");

            } else {

                System.out.println("Registrasi gagal!");
                e.printStackTrace();
            }
        }

        // Mengembalikan false jika registrasi tidak berhasil.
        return false;
    }


    // ======================================================
    // 3. METHOD LOGIN
    // ======================================================

    // Method login digunakan untuk memeriksa nama dan password.
    //
    // Parameter:
    // name     = nama yang dimasukkan pengguna.
    // password = password yang dimasukkan pengguna.
    //
    // Return:
    // User = jika login berhasil.
    // null = jika login gagal.

    public User login(String name, String password) {

        // Memeriksa apakah nama atau password kosong.
        if (name == null || password == null ||
            name.isBlank() || password.isBlank()) {

            System.out.println("Nama dan password wajib diisi!");
            return null;
        }

        // Membersihkan spasi di awal dan akhir nama.
        name = name.trim();

        // Perintah SQL untuk mencari pengguna berdasarkan nama.
        String sql = "SELECT id, name, phone, password, role "
                + "FROM users WHERE name = ?";

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            // Memeriksa apakah koneksi database berhasil.
            if (connection == null) {
                return null;
            }

            // Menyiapkan query SELECT dengan parameter.
            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                // Mengisi parameter nama pada query.
                statement.setString(1, name);

                // Menjalankan query dan menyimpan hasilnya.
                try (ResultSet result = statement.executeQuery()) {

                    // Memeriksa apakah nama ditemukan.
                    if (result.next()) {

                        // Mengambil password hash dari database.
                        String storedHash =
                                result.getString("password");

                        // Memeriksa password yang dimasukkan
                        // dengan password hash yang tersimpan.
                        if (verifyPassword(password, storedHash)) {

                            // Mengambil ID pengguna dari database.
                            int id = result.getInt("id");

                            // Mengambil nama pengguna.
                            String userName = result.getString("name");

                            // Mengambil nomor HP pengguna.
                            String phone = result.getString("phone");

                            // Mengambil role pengguna.
                            String role = result.getString("role");

                            // Membuat objek User berdasarkan data database.
                            // Password tidak dimasukkan kembali ke objek
                            // agar hash tidak ikut terekspos.
                            User user = new User(
                                    id,
                                    userName,
                                    phone,
                                    "",
                                    role
                            );

                            System.out.println("Login berhasil!");

                            // Mengembalikan objek pengguna.
                            return user;

                        } else {

                            // Password tidak cocok.
                            System.out.println("Password salah!");
                            return null;
                        }

                    } else {

                        // Nama tidak ditemukan.
                        System.out.println("Nama tidak terdaftar!");
                        return null;
                    }
                }
            }

        } catch (SQLException e) {

            // Menampilkan pesan jika terjadi kesalahan database.
            System.out.println("Terjadi kesalahan saat login!");
            e.printStackTrace();
        }

        // Mengembalikan null jika login gagal.
        return null;
    }


    // ======================================================
    // 4. METHOD HASH PASSWORD
    // ======================================================

    // Hashing adalah proses mengubah password menjadi
    // rangkaian karakter yang tidak dapat dikembalikan
    // secara langsung menjadi password aslinya.
    //
    // PBKDF2 digunakan agar proses menebak password
    // menjadi lebih sulit dan membutuhkan waktu.
    //
    // Setiap password menggunakan salt acak yang berbeda.

    private String hashPassword(String password)
            throws GeneralSecurityException {

        // Membuat objek SecureRandom untuk menghasilkan salt acak.
        SecureRandom random = new SecureRandom();

        // Menyediakan array byte untuk menyimpan salt.
        byte[] salt = new byte[SALT_LENGTH];

        // Mengisi array salt dengan nilai acak.
        random.nextBytes(salt);

        // Membuat spesifikasi proses PBKDF2.
        PBEKeySpec spec = new PBEKeySpec(
                password.toCharArray(),
                salt,
                ITERATIONS,
                KEY_LENGTH
        );

        try {

            // Memilih algoritma PBKDF2 dengan HMAC SHA-256.
            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            // Menjalankan proses hashing.
            SecretKey secret = factory.generateSecret(spec);

            // Mengambil hasil hash dalam bentuk byte.
            byte[] hash = secret.getEncoded();

            // Mengubah salt dan hash menjadi teks Base64.
            String encodedSalt =
                    Base64.getEncoder().encodeToString(salt);

            String encodedHash =
                    Base64.getEncoder().encodeToString(hash);

            // Menggabungkan informasi algoritma, jumlah iterasi,
            // salt, dan hasil hash ke dalam satu string.
            return "pbkdf2$" + ITERATIONS
                    + "$" + encodedSalt
                    + "$" + encodedHash;

        } finally {

            // Membersihkan spesifikasi password setelah digunakan.
            spec.clearPassword();
        }
    }


    // ======================================================
    // 5. METHOD VERIFIKASI PASSWORD
    // ======================================================

    // Method ini membandingkan password yang dimasukkan pengguna
    // dengan hash password yang tersimpan di database.
    //
    // Password asli tidak dibandingkan langsung dengan hash.
    // Sistem melakukan hashing ulang menggunakan salt yang sama,
    // kemudian membandingkan hasilnya.

    private boolean verifyPassword(String password,
                                   String storedHash) {

        try {

            // Memisahkan informasi hash berdasarkan tanda $.
            String[] parts = storedHash.split("\\$");

            // Memastikan format hash sesuai.
            if (parts.length != 4 || !parts[0].equals("pbkdf2")) {
                return false;
            }

            // Mengambil jumlah iterasi dari hash tersimpan.
            int iterations = Integer.parseInt(parts[1]);

            // Mengambil salt dari format Base64.
            byte[] salt =
                    Base64.getDecoder().decode(parts[2]);

            // Mengambil hash asli dari database.
            byte[] originalHash =
                    Base64.getDecoder().decode(parts[3]);

            // Membuat spesifikasi hashing menggunakan salt yang sama.
            PBEKeySpec spec = new PBEKeySpec(
                    password.toCharArray(),
                    salt,
                    iterations,
                    originalHash.length * 8
            );

            try {

                // Memilih algoritma yang sama dengan proses register.
                SecretKeyFactory factory =
                        SecretKeyFactory.getInstance(
                                "PBKDF2WithHmacSHA256"
                        );

                // Menghasilkan hash dari password yang dimasukkan.
                byte[] enteredHash =
                        factory.generateSecret(spec).getEncoded();

                // Membandingkan kedua hash secara aman.
                return java.security.MessageDigest.isEqual(
                        originalHash,
                        enteredHash
                );

            } finally {

                // Membersihkan spesifikasi password.
                spec.clearPassword();
            }

        } catch (Exception e) {

            // Jika format atau proses verifikasi bermasalah.
            System.out.println("Verifikasi password gagal!");
            return false;
        }
    }
}
