
package project.ludesiin.test;

// Mengimpor class AuthService untuk menjalankan register dan login.
import project.ludesiin.service.AuthService;

// Mengimpor class User untuk menampung hasil login.
import project.ludesiin.model.User;

// Class AuthTest digunakan untuk menguji fitur autentikasi.
public class AuthTest {

    // Method main merupakan titik awal program dijalankan.
    public static void main(String[] args) {

        // ==============================================
        // 1. MEMBUAT OBJECT AUTHSERVICE
        // ==============================================

        // Membuat objek authService dari class AuthService.
        // Objek ini digunakan untuk memanggil method register()
        // dan login().
        AuthService authService = new AuthService();


        // ==============================================
        // 2. MENYIAPKAN DATA PENGGUNA
        // ==============================================

        // Menyiapkan nama pengguna yang akan didaftarkan.
        String name = "Pengguna Pengujian";

        // Menyiapkan email untuk akun pengujian.
        // Gunakan email yang belum terdaftar di database.
        String email = "uji.ludesiiin@gmail.com";

        // Menyiapkan password akun pengujian.
        // Password akan di-hash oleh AuthService sebelum disimpan.
        String password = "Ludesiin123";

        // Menentukan role pengguna sebagai pemilik restoran.
        String role = "OWNER";


        // ==============================================
        // 3. MENGUJI PROSES REGISTER
        // ==============================================

        System.out.println("================================");
        System.out.println("       PENGUJIAN REGISTER       ");
        System.out.println("================================");

        // Memanggil method register() dari AuthService.
        // Nilai true berarti registrasi berhasil.
        // Nilai false berarti registrasi gagal.
        boolean registerBerhasil = authService.register(
                name,
                email,
                password,
                role
        );

        // Memeriksa hasil proses registrasi.
        if (registerBerhasil) {

            System.out.println("Status: Registrasi berhasil!");

        } else {

            System.out.println("Status: Registrasi tidak berhasil.");
            System.out.println("Jika email sudah terdaftar, lanjutkan pengujian login.");
        }


        // ==============================================
        // 4. MENGUJI PROSES LOGIN
        // ==============================================

        System.out.println("\n================================");
        System.out.println("        PENGUJIAN LOGIN         ");
        System.out.println("================================");

        // Memanggil method login() menggunakan email
        // dan password yang sama dengan proses register.
        //
        // Jika berhasil, method login() mengembalikan objek User.
        // Jika gagal, method login() mengembalikan null.
        User penggunaLogin = authService.login(email, password);

        // Memeriksa apakah objek User berhasil diperoleh.
        if (penggunaLogin != null) {

            System.out.println("\nLogin berhasil!");
            System.out.println("Data pengguna yang login:");

            // Menampilkan data pengguna yang berhasil login.
            penggunaLogin.tampilkanInfo();

            // Memeriksa role pengguna.
            if (penggunaLogin.getRole().equals("OWNER")) {

                System.out.println("Akses: Dashboard Pemilik Restoran");

            } else if (penggunaLogin.getRole().equals("RECIPIENT")) {

                System.out.println("Akses: Dashboard Penerima Donasi");
            }

        } else {

            // Ditampilkan apabila login gagal.
            System.out.println("Login gagal!");
        }


        // ==============================================
        // 5. AKHIR PENGUJIAN
        // ==============================================

        System.out.println("\n================================");
        System.out.println("       PENGUJIAN SELESAI        ");
        System.out.println("================================");
    }
}
