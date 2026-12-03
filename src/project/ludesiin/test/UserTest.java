
package project.ludesiin.test;

// ==========================================================
// IMPORT CLASS
// ==========================================================

// Mengimpor class User dari package model.
// Import digunakan agar class User dapat digunakan
// di dalam class UserTest tanpa menuliskan nama package lengkap.
import project.ludesiin.model.User;

// ==========================================================
// CLASS USERTEST
// ==========================================================

// Class UserTest digunakan untuk menguji fungsi-fungsi
// yang terdapat di dalam class User.
//
// Pengujian dilakukan untuk memastikan bahwa:
// 1. Constructor dapat membuat objek.
// 2. Getter dapat mengambil nilai atribut.
// 3. Setter dapat mengubah nilai atribut.
// 4. Method tampilkanInfo() dapat menampilkan data.
//
// Class ini hanya digunakan untuk pengujian,
// bukan bagian utama dari aplikasi LUDESIIN.
public class UserTest {

    // ======================================================
    // METHOD MAIN
    // ======================================================

    // Method main merupakan titik awal program Java dijalankan.
    //
    // public  = dapat diakses dari luar class.
    // static  = dapat dijalankan tanpa membuat objek UserTest.
    // void    = tidak mengembalikan nilai.
    // main    = nama method utama program.
    // String[] args = parameter untuk menerima argumen program.
    public static void main(String[] args) {

        // ==============================================
        // 1. MEMBUAT OBJECT MENGGUNAKAN CONSTRUCTOR
        // ==============================================

        // Membuat objek bernama pengguna1 dari class User.
        //
        // Kata kunci new digunakan untuk membuat objek baru.
        // Ketika objek dibuat, constructor User() otomatis
        // dijalankan untuk memberikan nilai awal atribut.
        //
        // Urutan parameter harus sesuai dengan constructor:
        // 1. id       = 1
        // 2. name     = Salsa
        // 3. phone    = 081234567890
        // 4. password = passwordcontoh
        // 5. role     = OWNER
        User pengguna1 = new User(
                1,
                "Salsa",
                "081234567890",
                "passwordcontoh",
                "OWNER"
        );

        // Menampilkan judul data awal pengguna.
        System.out.println("===== DATA AWAL PENGGUNA =====");

        // Memanggil method tampilkanInfo() milik objek pengguna1.
        // Method ini akan menampilkan ID, nama, nomor HP, dan role.
        pengguna1.tampilkanInfo();


        // ==============================================
        // 2. MENGGUNAKAN GETTER
        // ==============================================

        // Getter digunakan untuk membaca nilai atribut
        // yang memiliki access modifier private.
        //
        // getName() digunakan untuk mengambil nama pengguna.
        // Nilai yang dikembalikan disimpan ke variabel namaPengguna.
        String namaPengguna = pengguna1.getName();

        // getPhone() digunakan untuk mengambil nomor HP pengguna.
        // Nilainya disimpan ke variabel nomorHP.
        String nomorHP = pengguna1.getPhone();

        // getRole() digunakan untuk mengambil jenis akun pengguna.
        // Nilainya disimpan ke variabel rolePengguna.
        String rolePengguna = pengguna1.getRole();

        // Menampilkan hasil pengambilan data menggunakan getter.
        System.out.println("\n===== HASIL GETTER =====");

        // Menampilkan nama yang berhasil diambil.
        System.out.println("Nama Pengguna : " + namaPengguna);

        // Menampilkan nomor HP yang berhasil diambil.
        System.out.println("Nomor HP      : " + nomorHP);

        // Menampilkan role yang berhasil diambil.
        System.out.println("Role          : " + rolePengguna);


        // ==============================================
        // 3. MENGGUNAKAN SETTER
        // ==============================================

        // Setter digunakan untuk mengubah nilai atribut
        // yang memiliki access modifier private.
        //
        // setName() digunakan untuk mengubah nama pengguna.
        // Nama awal Salsa diubah menjadi Salsabila.
        pengguna1.setName("Salsabila");

        // setPhone() digunakan untuk mengubah nomor HP pengguna.
        // Nomor HP awal diubah menjadi nomor baru.
        pengguna1.setPhone("081298765432");

        // setRole() digunakan untuk mengubah jenis akun pengguna.
        // Pada pengujian ini role tetap menggunakan OWNER.
        pengguna1.setRole("OWNER");

        // Menampilkan judul data setelah mengalami perubahan.
        System.out.println("\n===== DATA SETELAH DIUBAH =====");

        // Memanggil kembali method tampilkanInfo().
        // Hasilnya akan memperlihatkan data terbaru
        // setelah nilai atribut diubah menggunakan setter.
        pengguna1.tampilkanInfo();


        // ==============================================
        // 4. MENGUJI GETTER SETELAH SETTER
        // ==============================================

        // Mengambil kembali nama setelah diubah menggunakan setter.
        // Tujuannya untuk memastikan perubahan berhasil dilakukan.
        String namaTerbaru = pengguna1.getName();

        // Mengambil kembali nomor HP setelah diubah.
        String nomorHPTerbaru = pengguna1.getPhone();

        // Menampilkan hasil pengujian perubahan data.
        System.out.println("\n===== VERIFIKASI PERUBAHAN =====");

        // Menampilkan nama terbaru.
        System.out.println("Nama Terbaru : " + namaTerbaru);

        // Menampilkan nomor HP terbaru.
        System.out.println("No. HP Baru  : " + nomorHPTerbaru);


        // ==============================================
        // 5. PESAN AKHIR PENGUJIAN
        // ==============================================

        // Menampilkan pesan bahwa seluruh proses pengujian selesai.
        System.out.println("\nPengujian class User selesai!");
    }
}
