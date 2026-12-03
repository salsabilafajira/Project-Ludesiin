package project.ludesiin.model;

// Mengimpor LocalDate untuk mengelola tanggal kedaluwarsa.
import java.time.LocalDate;

// ==========================================================
// CLASS DONATION
// ==========================================================
// Class Donation merupakan blueprint atau cetakan objek donasi.
//
// Setiap objek Donation merepresentasikan satu donasi makanan
// yang dibuat oleh pemilik restoran dalam aplikasi LUDESIIN.
//
// Contoh:
// Donation donasi1 = new Donation(...);
public class Donation {

    // ======================================================
    // 1. ATRIBUT / FIELD
    // ======================================================
    // ENKAPSULASI:
    // Semua atribut menggunakan private agar tidak bisa
    // diakses dan diubah secara langsung dari luar class.
    //
    // Akses data dilakukan menggunakan getter dan setter.
    // int adalah tipe data primitif untuk bilangan bulat.
    // Menyimpan ID unik donasi dari database.
    private int id;

    // Menyimpan ID pengguna yang membuat donasi.
    // ID ini terhubung dengan kolom users.id.
    private int ownerId;

    // String adalah tipe data referensi untuk teks.
    // Menyimpan kode unik setiap donasi.
    private String donationCode;

    // Menyimpan nama makanan yang didonasikan.
    private String foodName;

    // int menyimpan jumlah makanan yang tersedia.
    private int quantity;

    // LocalDate adalah class Java untuk menyimpan tanggal.
    // Digunakan untuk mencatat tanggal kedaluwarsa makanan.
    private LocalDate expiryDate;

    // Menyimpan status donasi.
    // Contoh: AVAILABLE, RESERVED, COMPLETED, EXPIRED.
    private String status;
    
    // Atribut baru
    private String category = "-";
    private String createdAt = "";

// Getter dan setter
    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    // ======================================================
    // 2. CONSTRUCTOR
    // ======================================================
    // Constructor dijalankan ketika objek Donation dibuat.
    //
    // Parameter merupakan nilai yang dikirimkan ketika
    // objek Donation dibuat menggunakan kata kunci new.
    //
    // Constructor ini menerima seluruh data donasi.
    public Donation(int id, int ownerId, String donationCode,
            String foodName, int quantity,
            LocalDate expiryDate, String status) {

        // this digunakan untuk membedakan atribut objek
        // dengan parameter yang memiliki nama sama.
        this.id = id;

        // Mengisi ID pemilik restoran.
        this.ownerId = ownerId;

        // Mengisi kode unik donasi.
        this.donationCode = donationCode;

        // Mengisi nama makanan.
        this.foodName = foodName;

        // Mengisi jumlah makanan.
        this.quantity = quantity;

        // Mengisi tanggal kedaluwarsa.
        this.expiryDate = expiryDate;

        // Mengisi status donasi.
        this.status = status;
    }

    // ======================================================
    // 3. GETTER
    // ======================================================
    // Getter digunakan untuk membaca nilai atribut private.
    public int getId() {
        return id;
    }

    public int getOwnerId() {
        return ownerId;
    }

    public String getDonationCode() {
        return donationCode;
    }

    public String getFoodName() {
        return foodName;
    }

    public int getQuantity() {
        return quantity;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public String getStatus() {
        return status;
    }

    // ======================================================
    // 4. SETTER
    // ======================================================
    // Setter digunakan untuk mengubah nilai atribut private.
    public void setId(int id) {
        this.id = id;
    }

    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }

    public void setDonationCode(String donationCode) {
        this.donationCode = donationCode;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // ======================================================
    // 5. METHOD TAMBAHAN
    // ======================================================
    // Method tampilkanInfo() digunakan untuk menampilkan
    // informasi donasi ke console.
    //
    // void berarti method ini tidak mengembalikan nilai.
    public void tampilkanInfo() {

        System.out.println("ID Donasi       : " + id);
        System.out.println("ID Pemilik      : " + ownerId);
        System.out.println("Kode Donasi     : " + donationCode);
        System.out.println("Nama Makanan    : " + foodName);
        System.out.println("Jumlah          : " + quantity);
        System.out.println("Tanggal Expired : " + expiryDate);
        System.out.println("Status          : " + status);
    }
}
