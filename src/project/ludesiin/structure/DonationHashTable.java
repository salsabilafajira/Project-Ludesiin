
package project.ludesiin.structures;

// Mengimpor model Donation karena Hash Table
// akan menyimpan objek donasi.
import project.ludesiin.model.Donation;

// ==========================================================
// CLASS DONATIONHASHTABLE
// ==========================================================

// Class ini merupakan implementasi Hash Table buatan sendiri.
//
// Hash Table menyimpan data berdasarkan pasangan:
// KEY   = kode unik donasi (donationCode).
// VALUE = objek Donation.
//
// Metode collision yang digunakan adalah Separate Chaining.
//
// Kita tidak menggunakan HashMap bawaan Java.

public class DonationHashTable {

    // ======================================================
    // 1. INNER CLASS NODE
    // ======================================================

    // Node digunakan untuk menyimpan objek Donation.
    //
    // Setiap node memiliki:
    // 1. data = objek Donation.
    // 2. next = referensi menuju node berikutnya.
    //
    // Node digunakan untuk membuat rantai Linked List
    // pada setiap indeks Hash Table.

    private static class Node {

        // Menyimpan objek donasi.
        private Donation data;

        // Menunjuk node berikutnya jika terjadi collision.
        private Node next;

        // Constructor untuk membuat node baru.
        private Node(Donation data) {

            this.data = data;

            // Awalnya node belum terhubung ke node lain.
            this.next = null;
        }
    }


    // ======================================================
    // 2. ATRIBUT HASH TABLE
    // ======================================================

    // Menentukan jumlah indeks yang tersedia.
    //
    // Contoh kapasitas 10 berarti tersedia indeks:
    // 0, 1, 2, 3, 4, 5, 6, 7, 8, dan 9.
    private static final int CAPACITY = 10;

    // Array digunakan sebagai tempat menyimpan
    // referensi menuju node pertama pada setiap indeks.
    //
    // Setiap elemen array dapat menunjuk ke sebuah Node.
    private Node[] table;

    // Menyimpan jumlah objek Donation yang dimasukkan.
    private int size;


    // ======================================================
    // 3. CONSTRUCTOR
    // ======================================================

    // Constructor dijalankan ketika objek Hash Table dibuat.
    public DonationHashTable() {

        // Membuat array dengan kapasitas 10.
        table = new Node[CAPACITY];

        // Awalnya belum ada data yang disimpan.
        size = 0;
    }


    // ======================================================
    // 4. METHOD FUNGSI HASH
    // ======================================================

    // Fungsi hash mengubah kode donasi menjadi indeks array.
    //
    // Contoh:
    // "DON-001" akan dihitung menjadi sebuah angka indeks.
    //
    // Modulo (%) memastikan hasil indeks berada
    // dalam rentang 0 sampai CAPACITY - 1.
    private int hashFunction(String donationCode) {

        // Variabel untuk menampung hasil perhitungan hash.
        int hash = 0;

        // Membaca setiap karakter pada kode donasi.
        for (int i = 0; i < donationCode.length(); i++) {

            // charAt(i) mengambil karakter pada posisi i.
            //
            // Karakter diubah menjadi nilai numerik.
            // Nilai tersebut ditambahkan ke hash.
            hash = hash + donationCode.charAt(i);
        }

        // Menghasilkan indeks penyimpanan.
        return hash % CAPACITY;
    }


    // ======================================================
    // 5. METHOD MENGHITUNG JUMLAH DATA
    // ======================================================

    // Mengembalikan jumlah objek yang tersimpan.
    public int getSize() {

        return size;
    }


    // ======================================================
    // 6. METHOD CEK KOSONG
    // ======================================================

    // Jika size sama dengan nol,
    // berarti Hash Table belum memiliki data.
    public boolean isEmpty() {

        return size == 0;
    }


    // ======================================================
    // 7. METHOD MENAMBAHKAN DONASI
    // ======================================================

    // Menambahkan objek Donation ke Hash Table.
    //
    // Kode donasi digunakan sebagai KEY.
    // Objek Donation menjadi VALUE.
    //
    // Jika dua kode menghasilkan indeks sama,
    // Separate Chaining digunakan untuk menangani collision.
    public boolean tambah(Donation donation) {

        // Memastikan objek donasi tidak kosong.
        if (donation == null
                || donation.getDonationCode() == null
                || donation.getDonationCode().isBlank()) {

            System.out.println("Data donasi tidak valid!");
            return false;
        }

        // Menghitung indeks berdasarkan kode donasi.
        int index = hashFunction(donation.getDonationCode());

        // Mengambil node pertama pada indeks tersebut.
        Node current = table[index];

        // Memeriksa apakah kode donasi sudah tersedia.
        while (current != null) {

            // Membandingkan kode yang sudah tersimpan
            // dengan kode donasi yang akan dimasukkan.
            if (current.data.getDonationCode()
                    .equals(donation.getDonationCode())) {

                // Mencegah kode donasi yang sama dimasukkan dua kali.
                System.out.println("Kode donasi sudah digunakan!");
                return false;
            }

            // Berpindah ke node berikutnya.
            current = current.next;
        }

        // Membuat node baru untuk menyimpan donasi.
        Node nodeBaru = new Node(donation);

        // Jika indeks masih kosong,
        // node baru langsung menjadi node pertama.
        if (table[index] == null) {

            table[index] = nodeBaru;

        } else {

            // Jika indeks sudah memiliki node,
            // berarti terdapat collision.
            //
            // Node baru dimasukkan ke bagian awal rantai.
            nodeBaru.next = table[index];

            // Memperbarui node pertama pada indeks tersebut.
            table[index] = nodeBaru;
        }

        // Menambah jumlah data.
        size++;

        System.out.println("Donasi berhasil ditambahkan ke Hash Table!");

        return true;
    }


    // ======================================================
    // 8. METHOD MENCARI DONASI
    // ======================================================

    // Mencari objek Donation berdasarkan kode unik.
    //
    // Jika ditemukan, mengembalikan objek Donation.
    // Jika tidak ditemukan, mengembalikan null.
    public Donation cari(String donationCode) {

        // Memastikan kode pencarian tidak kosong.
        if (donationCode == null || donationCode.isBlank()) {

            return null;
        }

        // Menghitung indeks berdasarkan kode donasi.
        int index = hashFunction(donationCode);

        // Mengambil node pertama pada indeks tersebut.
        Node current = table[index];

        // Menelusuri rantai node pada indeks tersebut.
        while (current != null) {

            // Membandingkan kode donasi.
            if (current.data.getDonationCode().equals(donationCode)) {

                // Mengembalikan data jika ditemukan.
                return current.data;
            }

            // Jika belum ditemukan,
            // periksa node berikutnya.
            current = current.next;
        }

        // Jika seluruh rantai sudah diperiksa,
        // tetapi data tidak ditemukan.
        return null;
    }


    // ======================================================
    // 9. METHOD MENGUBAH DONASI
    // ======================================================

    // Mengubah objek Donation berdasarkan kode lama.
    //
    // Kode lama digunakan untuk menemukan lokasi data.
    // Objek Donation baru digunakan untuk mengganti datanya.
    public boolean ubah(String donationCode, Donation donationBaru) {

        // Memastikan data baru valid.
        if (donationBaru == null
                || donationBaru.getDonationCode() == null
                || !donationCode.equals(donationBaru.getDonationCode())) {

            System.out.println("Data pengganti tidak valid!");
            return false;
        }

        // Menghitung indeks dari kode lama.
        int index = hashFunction(donationCode);

        // Memulai pencarian dari node pertama.
        Node current = table[index];

        while (current != null) {

            // Jika kode ditemukan,
            // ganti objek Donation pada node tersebut.
            if (current.data.getDonationCode().equals(donationCode)) {

                current.data = donationBaru;

                System.out.println("Donasi berhasil diperbarui!");

                return true;
            }

            // Berpindah ke node selanjutnya.
            current = current.next;
        }

        // Data tidak ditemukan.
        return false;
    }


    // ======================================================
    // 10. METHOD MENGHAPUS DONASI
    // ======================================================

    // Menghapus data berdasarkan kode donasi.
    public boolean hapus(String donationCode) {

        // Memastikan kode tidak kosong.
        if (donationCode == null || donationCode.isBlank()) {

            return false;
        }

        // Menentukan indeks tempat data disimpan.
        int index = hashFunction(donationCode);

        // current menunjuk node yang sedang diperiksa.
        Node current = table[index];

        // previous menunjuk node sebelum current.
        Node previous = null;

        // Menelusuri rantai sampai kode ditemukan.
        while (current != null
                && !current.data.getDonationCode().equals(donationCode)) {

            // Menyimpan posisi node sebelumnya.
            previous = current;

            // Berpindah ke node berikutnya.
            current = current.next;
        }

        // Jika tidak ditemukan, proses penghapusan gagal.
        if (current == null) {

            return false;
        }

        // Jika previous null,
        // berarti node yang dihapus adalah node pertama.
        if (previous == null) {

            // Node pertama diganti dengan node berikutnya.
            table[index] = current.next;

        } else {

            // Jika node berada di tengah atau akhir,
            // node sebelumnya melewati node yang dihapus.
            previous.next = current.next;
        }

        // Mengurangi jumlah data.
        size--;

        System.out.println("Donasi berhasil dihapus dari Hash Table!");

        return true;
    }


    // ======================================================
    // 11. METHOD MENAMPILKAN HASH TABLE
    // ======================================================

    // Menampilkan seluruh indeks beserta rantai node.
    public void tampilkanSemua() {

        System.out.println("\n===== ISI HASH TABLE =====");

        // Memeriksa seluruh indeks array.
        for (int i = 0; i < CAPACITY; i++) {

            // Menampilkan nomor indeks.
            System.out.print("Indeks " + i + " : ");

            // Mengambil node pertama pada indeks tersebut.
            Node current = table[i];

            // Menelusuri seluruh rantai node.
            while (current != null) {

                // Menampilkan kode donasi.
                System.out.print(
                        "[" + current.data.getDonationCode() + "]"
                );

                // Jika masih ada node berikutnya,
                // tampilkan tanda panah.
                if (current.next != null) {

                    System.out.print(" -> ");
                }

                // Berpindah ke node berikutnya.
                current = current.next;
            }

            // Jika indeks kosong, tampilkan EMPTY.
            if (table[i] == null) {

                System.out.print("EMPTY");
            }

            System.out.println();
        }

        System.out.println("Jumlah data: " + size);
    }
}
