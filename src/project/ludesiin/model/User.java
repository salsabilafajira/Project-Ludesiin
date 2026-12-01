
package project.ludesiin.model;

// ==========================================================
// CLASS USER
// ==========================================================

// Class merupakan cetakan (blueprint) untuk membuat objek.
// Class User digunakan untuk merepresentasikan satu pengguna
// dalam aplikasi LUDESIIN, baik OWNER maupun RECIPIENT.
//
// Contohnya:
// User pengguna1 = new User(...);
//
// Dari class User, kita bisa membuat banyak objek pengguna
// dengan data yang berbeda-beda.
public class User {

    // ======================================================
    // 1. ATRIBUT / FIELD / VARIABEL INSTANCE
    // ======================================================

    // ENKAPSULASI (ENCAPSULATION):
    // Enkapsulasi adalah konsep OOP yang membungkus data
    // dan memberikan batasan akses terhadap data tersebut.
    //
    // Kata kunci private digunakan agar atribut hanya bisa
    // diakses secara langsung dari dalam class User.
    //
    // Class lain tidak bisa sembarangan mengubah atribut
    // secara langsung. Untuk mengaksesnya digunakan getter
    // dan setter.
    //
    // Tujuan enkapsulasi:
    // 1. Melindungi data agar tidak diakses sembarangan.
    // 2. Mengontrol proses perubahan nilai atribut.
    // 3. Membuat kode lebih terstruktur dan aman.

    // TIPE DATA PRIMITIF:
    // int adalah tipe data primitif untuk menyimpan bilangan bulat.
    // Variabel id digunakan untuk menyimpan ID pengguna.
    private int id;

    // TIPE DATA REFERENSI:
    // String merupakan tipe data referensi yang digunakan
    // untuk menyimpan teks.
    // Variabel name menyimpan nama pengguna.
    private String name;

    // Variabel email menyimpan alamat email pengguna.
    private String email;

    // Variabel password menyimpan password pengguna.
    // Dalam aplikasi sebenarnya, password harus di-hash
    // sebelum disimpan ke database.
    private String password;

    // Variabel role menyimpan jenis akun pengguna.
    // OWNER = pemilik restoran.
    // RECIPIENT = penerima donasi makanan.
    private String role;


    // ======================================================
    // 2. CONSTRUCTOR
    // ======================================================

    // CONSTRUCTOR:
    // Constructor adalah bagian khusus dalam class yang
    // otomatis dijalankan ketika sebuah objek dibuat.
    //
    // Ciri-ciri constructor:
    // 1. Namanya harus sama dengan nama class.
    // 2. Tidak memiliki tipe pengembalian (return type).
    // 3. Digunakan untuk memberikan nilai awal atribut.
    //
    // Parameter adalah variabel yang menerima nilai dari
    // luar ketika constructor dipanggil.
    //
    // Contoh pemanggilan:
    // User pengguna1 = new User(
    //     1, "Salsa", "salsa@gmail.com", "12345", "OWNER"
    // );

    public User(int id, String name, String email,
                String password, String role) {

        // KATA KUNCI this:
        // this digunakan untuk menunjuk atribut milik objek
        // saat terdapat nama yang sama dengan parameter.
        //
        // this.id berarti atribut id milik objek.
        // id di sebelah kanan berarti parameter constructor.
        this.id = id;

        // Memberikan nilai parameter name ke atribut name.
        this.name = name;

        // Memberikan nilai parameter email ke atribut email.
        this.email = email;

        // Memberikan nilai parameter password ke atribut password.
        this.password = password;

        // Memberikan nilai parameter role ke atribut role.
        this.role = role;
    }


    // ======================================================
    // 3. GETTER
    // ======================================================

    // GETTER:
    // Getter adalah method yang digunakan untuk mengambil
    // atau membaca nilai atribut yang bersifat private.
    //
    // Getter biasanya menggunakan kata get diikuti nama atribut.
    //
    // Contoh:
    // String nama = pengguna1.getName();
    //
    // Dengan getter, class lain dapat membaca data tanpa
    // mengakses atribut private secara langsung.

    public int getId() {

        // Mengembalikan nilai atribut id.
        // return digunakan untuk mengirimkan hasil method
        // kepada bagian kode yang memanggilnya.
        return id;
    }

    public String getName() {

        // Mengembalikan nama pengguna.
        return name;
    }

    public String getEmail() {

        // Mengembalikan email pengguna.
        return email;
    }

    public String getPassword() {

        // Mengembalikan password pengguna.
        // Dalam aplikasi nyata, hindari menyediakan getter
        // password jika tidak benar-benar diperlukan.
        return password;
    }

    public String getRole() {

        // Mengembalikan jenis akun pengguna.
        return role;
    }


    // ======================================================
    // 4. SETTER
    // ======================================================

    // SETTER:
    // Setter adalah method yang digunakan untuk mengubah
    // atau memberikan nilai baru pada atribut private.
    //
    // Setter biasanya menggunakan kata set diikuti nama atribut.
    //
    // Contoh:
    // pengguna1.setName("Budi");
    //
    // Setter memungkinkan perubahan data dilakukan melalui
    // method sehingga validasi dapat ditambahkan di dalamnya.

    public void setId(int id) {

        // Mengubah nilai atribut id dengan nilai parameter id.
        this.id = id;
    }

    public void setName(String name) {

        // Mengubah nama pengguna.
        this.name = name;
    }

    public void setEmail(String email) {

        // Mengubah email pengguna.
        this.email = email;
    }

    public void setPassword(String password) {

        // Mengubah password pengguna.
        // Nantinya perubahan password perlu melalui proses hash.
        this.password = password;
    }

    public void setRole(String role) {

        // Mengubah jenis akun pengguna.
        this.role = role;
    }


    // ======================================================
    // 5. METHOD TAMBAHAN
    // ======================================================

    // METHOD:
    // Method adalah blok kode yang dibuat untuk menjalankan
    // tugas tertentu dan dapat dipanggil ketika dibutuhkan.
    //
    // Method tampilkanInfo() digunakan untuk menampilkan
    // informasi pengguna ke layar melalui console.
    //
    // void berarti method ini tidak mengembalikan nilai.

    public void tampilkanInfo() {

        // Menampilkan ID pengguna.
        System.out.println("ID       : " + id);

        // Menampilkan nama pengguna.
        System.out.println("Nama     : " + name);

        // Menampilkan email pengguna.
        System.out.println("Email    : " + email);

        // Menampilkan role atau jenis akun pengguna.
        System.out.println("Role     : " + role);

        // Password sengaja tidak ditampilkan untuk menjaga
        // kerahasiaan informasi pengguna.
    }
}
