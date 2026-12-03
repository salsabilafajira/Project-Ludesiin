package project.ludesiin.structures;

// Mengimpor model Donation.
// Linked List akan menyimpan objek Donation,
// bukan hanya data String atau Integer.
import project.ludesiin.model.Donation;

// ==========================================================
// CLASS DONATIONLINKEDLIST
// ==========================================================
// Class ini merupakan implementasi struktur data
// Singly Linked List untuk menyimpan objek donasi.
//
// Singly Linked List berarti setiap node hanya memiliki
// satu referensi menuju node berikutnya.
//
// Kita tidak menggunakan LinkedList bawaan Java.
// Seluruh mekanismenya dibuat sendiri.
public class DonationLinkedList {

    // ======================================================
    // 1. INNER CLASS NODE
    // ======================================================
    // Node adalah bagian dasar dari Linked List.
    //
    // Setiap Node memiliki dua bagian:
    // 1. data     = objek Donation yang disimpan.
    // 2. next     = referensi menuju Node berikutnya.
    //
    // static berarti class Node dapat digunakan oleh
    // DonationLinkedList tanpa harus membuat objek
    // DonationLinkedList terlebih dahulu.
    private static class Node {

        // Menyimpan objek Donation.
        // Donation merupakan tipe data referensi.
        private Donation data;

        // Menyimpan alamat referensi Node berikutnya.
        // Jika tidak ada node selanjutnya, nilainya null.
        private Node next;

        // Constructor Node.
        //
        // Constructor dipanggil ketika kita membuat
        // node baru menggunakan kata kunci new.
        private Node(Donation data) {

            // Mengisi data node dengan objek Donation.
            this.data = data;

            // Node baru awalnya belum terhubung
            // dengan node lainnya.
            this.next = null;
        }
    }

    // ======================================================
    // 2. ATRIBUT LINKED LIST
    // ======================================================
    // head merupakan referensi menuju node pertama.
    //
    // Jika head bernilai null, berarti Linked List kosong.
    private Node head;

    // tail merupakan referensi menuju node terakhir.
    //
    // Atribut ini membantu proses penambahan node
    // di bagian akhir agar tidak perlu mencari dari awal.
    private Node tail;

    // size menyimpan jumlah node yang ada di Linked List.
    // int merupakan tipe data primitif.
    private int size;

    // ======================================================
    // 3. CONSTRUCTOR
    // ======================================================
    // Constructor dijalankan ketika objek Linked List dibuat.
    public DonationLinkedList() {

        // Awalnya belum ada node pertama.
        head = null;

        // Awalnya belum ada node terakhir.
        tail = null;

        // Jumlah data masih nol.
        size = 0;
    }

    // ======================================================
    // 4. METHOD CEK KOSONG
    // ======================================================
    // Method boolean mengembalikan true atau false.
    //
    // Jika head null, berarti belum ada data.
    public boolean isEmpty() {

        return head == null;
    }

    // ======================================================
    // 5. METHOD MENGHITUNG JUMLAH NODE
    // ======================================================
    // Method ini mengembalikan jumlah data
    // yang sedang tersimpan di Linked List.
    public int getSize() {

        return size;
    }

    // ======================================================
    // 6. METHOD MENAMBAHKAN DONASI
    // ======================================================
    // Method ini menambahkan objek Donation
    // ke bagian paling belakang Linked List.
    //
    // Proses ini disebut insert at tail.
    public void tambah(Donation donation) {

        // Membuat node baru yang menyimpan objek Donation.
        Node nodeBaru = new Node(donation);

        // Jika Linked List masih kosong,
        // node baru menjadi head sekaligus tail.
        if (isEmpty()) {

            head = nodeBaru;
            tail = nodeBaru;

        } else {

            // Jika sudah ada data,
            // node terakhir menunjuk ke node baru.
            tail.next = nodeBaru;

            // Memperbarui tail agar menunjuk
            // ke node yang baru saja ditambahkan.
            tail = nodeBaru;
        }

        // Menambah jumlah node sebanyak satu.
        size++;

        System.out.println("Donasi berhasil dimasukkan ke Linked List!");
    }

    // ======================================================
    // 7. METHOD MENAMPILKAN SELURUH DONASI
    // ======================================================
    // Menelusuri Linked List dari head sampai node terakhir.
    public void tampilkanSemua() {

        // Memeriksa apakah Linked List kosong.
        if (isEmpty()) {

            System.out.println("Linked List masih kosong!");
            return;
        }

        System.out.println("\n===== DATA DONASI LINKED LIST =====");

        // current adalah variabel referensi sementara.
        // Awalnya menunjuk ke node pertama.
        Node current = head;

        // Selama current tidak null,
        // berarti masih ada node yang dapat dibaca.
        while (current != null) {

            // Menampilkan data dari node saat ini.
            current.data.tampilkanInfo();

            System.out.println("-------------------------");

            // Berpindah ke node berikutnya.
            current = current.next;
        }

        System.out.println("Jumlah donasi: " + size);
    }

    // ======================================================
    // 8. METHOD MENCARI DONASI BERDASARKAN KODE
    // ======================================================
    // Method ini mencari donasi menggunakan donationCode.
    //
    // Return Donation berarti mengembalikan objek Donation
    // jika data berhasil ditemukan.
    //
    // Jika tidak ditemukan, hasilnya null.
    public Donation cari(String donationCode) {

        // Memulai pencarian dari node pertama.
        Node current = head;

        // Menelusuri setiap node sampai akhir.
        while (current != null) {

            // Membandingkan kode donasi.
            // equals() digunakan untuk membandingkan isi String.
            if (current.data.getDonationCode().equals(donationCode)) {

                // Mengembalikan objek yang ditemukan.
                return current.data;
            }

            // Berpindah ke node berikutnya.
            current = current.next;
        }

        // Jika seluruh node sudah diperiksa
        // tetapi tidak ditemukan, kembalikan null.
        return null;
    }

    // ======================================================
    // 9. METHOD MENGHAPUS DONASI BERDASARKAN KODE
    // ======================================================
    // Method ini menghapus node berdasarkan kode donasi.
    //
    // boolean true berarti berhasil dihapus.
    // boolean false berarti data tidak ditemukan.
    public boolean hapus(String donationCode) {

        // Jika Linked List kosong, tidak ada data yang dihapus.
        if (isEmpty()) {

            return false;
        }

        // current menunjuk ke node yang sedang diperiksa.
        Node current = head;

        // previous menyimpan node sebelum current.
        // Awalnya null karena head belum memiliki node sebelumnya.
        Node previous = null;

        // Mencari node berdasarkan kode donasi.
        while (current != null
                && !current.data.getDonationCode().equals(donationCode)) {

            // Menyimpan posisi node saat ini.
            previous = current;

            // Berpindah ke node selanjutnya.
            current = current.next;
        }

        // Jika current null, data tidak ditemukan.
        if (current == null) {

            return false;
        }

        // KASUS 1:
        // Node yang dihapus adalah node pertama.
        if (current == head) {

            // Head berpindah ke node berikutnya.
            head = head.next;

        } else {

            // KASUS 2:
            // Node yang dihapus berada di tengah
            // atau di bagian akhir.
            //
            // Node sebelumnya langsung menunjuk
            // ke node setelah current.
            previous.next = current.next;
        }

        // Jika node yang dihapus merupakan node terakhir,
        // tail harus diperbarui.
        if (current == tail) {

            // Node sebelumnya menjadi node terakhir.
            tail = previous;
        }

        // Mengurangi jumlah node.
        size--;

        // Jika list menjadi kosong setelah penghapusan,
        // pastikan head dan tail sama-sama null.
        if (size == 0) {

            head = null;
            tail = null;
        }

        return true;
    }

    // ======================================================
    // 10. METHOD MENGUBAH DONASI BERDASARKAN KODE
    // ======================================================
    // Method ini mengganti objek Donation yang tersimpan
    // pada node dengan objek Donation yang baru.
    //
    // Kode donasi lama digunakan sebagai identitas pencarian.
    public boolean ubah(String donationCode, Donation donationBaru) {

        // Memulai pencarian dari node pertama.
        Node current = head;

        while (current != null) {

            // Mencari node dengan kode yang sesuai.
            if (current.data.getDonationCode().equals(donationCode)) {

                // Mengganti objek Donation pada node.
                current.data = donationBaru;

                return true;
            }

            // Berpindah ke node berikutnya.
            current = current.next;
        }

        // Jika tidak ditemukan.
        return false;
    }

    // Mengembalikan seluruh donasi sebagai List agar bisa ditampilkan di JTable.
    public java.util.List<Donation> keList() {
        java.util.List<Donation> hasil = new java.util.ArrayList<>();
        Node current = head;
        while (current != null) {
            hasil.add(current.data);
            current = current.next;
        }
        return hasil;
    }
}
