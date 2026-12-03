
package project.ludesiin.model;

// ==========================================================
// CLASS REQUEST
// ==========================================================

// Class Request merupakan blueprint atau cetakan untuk
// membuat objek permintaan makanan dalam aplikasi LUDESIIN.
//
// Satu objek Request mewakili satu permintaan makanan
// yang diajukan oleh seorang recipient.
//
// Data Request diambil dari tabel request, users, dan donations.
// Objek Request nantinya juga dapat digunakan dalam Queue.

public class Request {

    // ======================================================
    // 1. ATRIBUT (ENCAPSULATION)
    // ======================================================

    // Atribut private hanya dapat diakses secara langsung
    // dari dalam class Request.
    // Konsep membatasi akses atribut ini disebut Encapsulation.

    // Menyimpan ID unik dari permintaan makanan.
    // Tipe int digunakan karena ID berupa bilangan bulat.
    private int id;

    // Menyimpan ID donasi yang diminta oleh recipient.
    private int donationId;

    // Menyimpan ID pengguna yang mengajukan permintaan.
    private int recipientId;

    // Menyimpan jumlah makanan yang diminta.
    private int quantity;

    // Menyimpan status permintaan makanan.
    // Contoh: waiting, approved, rejected, completed.
    // Tipe String digunakan karena status berupa teks.
    private String status;

    // Menyimpan nama recipient yang mengajukan permintaan.
    // Data ini diperoleh dari tabel users.
    private String recipientName;

    // Menyimpan nama makanan yang didonasikan.
    // Data ini diperoleh dari tabel donations.
    private String foodName;

    // Menyimpan waktu ketika permintaan dibuat.
    // Data ini diperoleh dari kolom created_at.
    private String createdAt;


    // ======================================================
    // 2. CONSTRUCTOR LENGKAP
    // ======================================================

    // Constructor merupakan method khusus yang dipanggil
    // ketika objek Request dibuat menggunakan kata kunci new.
    //
    // Constructor ini menerima 8 parameter agar seluruh
    // informasi permintaan dapat disimpan dalam satu objek.
    //
    // Urutan parameter harus sesuai dengan pemanggilan
    // constructor di dalam RequestDAO.java.

    public Request(
            int id,
            int donationId,
            int recipientId,
            int quantity,
            String status,
            String recipientName,
            String foodName,
            String createdAt
    ) {

        // Kata kunci this digunakan untuk membedakan
        // atribut milik objek dengan parameter constructor.

        this.id = id;
        this.donationId = donationId;
        this.recipientId = recipientId;
        this.quantity = quantity;
        this.status = status;
        this.recipientName = recipientName;
        this.foodName = foodName;
        this.createdAt = createdAt;
    }


    // ======================================================
    // 3. GETTER
    // ======================================================

    // Getter adalah method untuk mengambil nilai atribut
    // private dari luar class Request.
    //
    // Tipe data return harus sesuai dengan tipe atributnya.

    // Mengembalikan ID permintaan.
    public int getId() {
        return id;
    }

    // Mengembalikan ID donasi.
    public int getDonationId() {
        return donationId;
    }

    // Mengembalikan ID recipient.
    public int getRecipientId() {
        return recipientId;
    }

    // Mengembalikan jumlah makanan.
    public int getQuantity() {
        return quantity;
    }

    // Mengembalikan status permintaan.
    public String getStatus() {
        return status;
    }

    // Mengembalikan nama recipient.
    public String getRecipientName() {
        return recipientName;
    }

    // Mengembalikan nama makanan.
    public String getFoodName() {
        return foodName;
    }

    // Mengembalikan waktu pembuatan permintaan.
    public String getCreatedAt() {
        return createdAt;
    }


    // ======================================================
    // 4. SETTER
    // ======================================================

    // Setter adalah method untuk mengubah nilai atribut
    // private melalui method yang disediakan oleh class.
    //
    // Setter menggunakan parameter dengan tipe data
    // yang sesuai dengan atribut yang ingin diubah.

    // Mengubah ID permintaan.
    public void setId(int id) {
        this.id = id;
    }

    // Mengubah ID donasi.
    public void setDonationId(int donationId) {
        this.donationId = donationId;
    }

    // Mengubah ID recipient.
    public void setRecipientId(int recipientId) {
        this.recipientId = recipientId;
    }

    // Mengubah jumlah makanan.
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Mengubah status permintaan.
    public void setStatus(String status) {
        this.status = status;
    }

    // Mengubah nama recipient.
    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }

    // Mengubah nama makanan.
    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    // Mengubah waktu pembuatan permintaan.
    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }


    // ======================================================
    // 5. METHOD TAMPILKAN INFORMASI
    // ======================================================

    // Method ini digunakan untuk menampilkan seluruh
    // informasi permintaan melalui Output/Console.
    //
    // void berarti method tidak mengembalikan nilai.

    public void tampilkanInfo() {

        System.out.println("ID Permintaan : " + id);
        System.out.println("ID Donasi     : " + donationId);
        System.out.println("ID Penerima   : " + recipientId);
        System.out.println("Jumlah        : " + quantity);
        System.out.println("Status        : " + status);
        System.out.println("Nama Penerima : " + recipientName);
        System.out.println("Nama Makanan  : " + foodName);
        System.out.println("Dibuat Pada   : " + createdAt);
    }
}
