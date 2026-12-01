
package project.ludesiin.test;

// Mengimpor class User dari package model.
// Class User akan digunakan untuk membuat objek pengguna.
import project.ludesiin.model.User;

// Class UserTest digunakan untuk menguji fungsi class User.
public class UserTest {

    // Method main merupakan titik awal program dijalankan.
    public static void main(String[] args) {

        // ==============================================
        // 1. MEMBUAT OBJECT MENGGUNAKAN CONSTRUCTOR
        // ==============================================

        // Membuat objek bernama pengguna1 dari class User.
        //
        // Kata kunci new digunakan untuk membuat objek baru.
        // Constructor User() langsung dijalankan untuk
        // memberikan nilai awal pada atribut objek.
        //
        // Urutan parameter:
        // id, name, email, password, role.
        User pengguna1 = new User(
                1,
                "Salsa",
                "salsa@gmail.com",
                "passwordcontoh",
                "OWNER"
        );

        // Menampilkan informasi awal pengguna.
        System.out.println("===== DATA AWAL PENGGUNA =====");

        // Memanggil method tampilkanInfo() milik objek pengguna1.
        pengguna1.tampilkanInfo();


        // ==============================================
        // 2. MENGGUNAKAN GETTER
        // ==============================================

        // Getter digunakan untuk mengambil nilai atribut
        // yang memiliki hak akses private.
        //
        // getName() mengambil nilai atribut name.
        // Nilainya disimpan ke variabel namaPengguna.
        String namaPengguna = pengguna1.getName();

        // Menampilkan hasil pengambilan data menggunakan getter.
        System.out.println("\nNama dari Getter: " + namaPengguna);


        // ==============================================
        // 3. MENGGUNAKAN SETTER
        // ==============================================

        // Setter digunakan untuk mengubah nilai atribut.
        //
        // setName() mengubah nama pengguna1.
        // Nama awal Salsa diubah menjadi Salsabila.
        pengguna1.setName("Salsabila");

        // Mengubah email pengguna menggunakan setter.
        pengguna1.setEmail("salsabila@gmail.com");

        // Menampilkan informasi setelah data diubah.
        System.out.println("\n===== DATA SETELAH DIUBAH =====");

        // Memanggil kembali method tampilkanInfo().
        // Hasilnya akan memperlihatkan nama dan email terbaru.
        pengguna1.tampilkanInfo();


        // ==============================================
        // 4. MENGUJI ATRIBUT ROLE
        // ==============================================

        // Mengambil role pengguna menggunakan getter.
        String rolePengguna = pengguna1.getRole();

        // Menampilkan jenis akun pengguna.
        System.out.println("\nRole Pengguna: " + rolePengguna);

        // Menampilkan pesan bahwa pengujian selesai.
        System.out.println("\nPengujian class User selesai!");
    }
}
