
package project.ludesiin.model;

// ==========================================================
// CLASS REQUEST
// ==========================================================

// Class Request merepresentasikan permintaan makanan
// yang diajukan oleh penerima dalam aplikasi LUDESIIN.
//
// Objek Request nantinya akan dimasukkan ke Queue.

public class Request {

    // ======================================================
    // 1. ATRIBUT
    // ======================================================

    // ID permintaan dari database.
    private int id;

    // ID donasi yang diminta oleh penerima.
    private int donationId;

    // ID pengguna yang mengajukan permintaan.
    private int recipientId;

    // Jumlah makanan yang diminta.
    private int quantity;

    // Status permintaan.
    // Contoh: WAITING, APPROVED, REJECTED, COMPLETED.
    private String status;


    // ======================================================
    // 2. CONSTRUCTOR
    // ======================================================

    // Constructor digunakan untuk mengisi atribut
    // ketika objek Request dibuat.
    public Request(int id, int donationId,
                   int recipientId, int quantity,
                   String status) {

        this.id = id;
        this.donationId = donationId;
        this.recipientId = recipientId;
        this.quantity = quantity;
        this.status = status;
    }


    // ======================================================
    // 3. GETTER
    // ======================================================

    // Getter digunakan untuk mengambil nilai atribut private.

    public int getId() {
        return id;
    }

    public int getDonationId() {
        return donationId;
    }

    public int getRecipientId() {
        return recipientId;
    }

    public int getQuantity() {
        return quantity;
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

    public void setDonationId(int donationId) {
        this.donationId = donationId;
    }

    public void setRecipientId(int recipientId) {
        this.recipientId = recipientId;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    // ======================================================
    // 5. METHOD TAMPILKAN INFORMASI
    // ======================================================

    public void tampilkanInfo() {

        System.out.println("ID Permintaan : " + id);
        System.out.println("ID Donasi     : " + donationId);
        System.out.println("ID Penerima   : " + recipientId);
        System.out.println("Jumlah        : " + quantity);
        System.out.println("Status        : " + status);
    }
}
