package project.ludesiin.structures;

// Mengimpor model Request yang akan disimpan.
import project.ludesiin.model.Request;

// ==========================================================
// CLASS REQUESTQUEUE
// ==========================================================
// Class ini merupakan implementasi struktur data Queue.
//
// Prinsip yang digunakan adalah FIFO:
// First In, First Out.
//
// Data yang pertama masuk akan menjadi data pertama
// yang dikeluarkan.
//
// Implementasi dibuat menggunakan Node secara manual.
public class RequestQueue {

    // ======================================================
    // 1. INNER CLASS NODE
    // ======================================================
    // Node adalah tempat untuk menyimpan satu objek Request.
    //
    // Setiap node mempunyai:
    // 1. data = objek Request.
    // 2. next = referensi node berikutnya.
    private static class Node {

        // Menyimpan objek Request.
        private Request data;

        // Menghubungkan node dengan node selanjutnya.
        private Node next;

        // Constructor untuk membuat node baru.
        private Node(Request data) {

            this.data = data;

            // Awalnya belum terhubung ke node lain.
            this.next = null;
        }
    }

    // ======================================================
    // 2. ATRIBUT QUEUE
    // ======================================================
    // front menunjuk node paling depan.
    //
    // Node pada front akan dikeluarkan terlebih dahulu.
    private Node front;

    // rear menunjuk node paling belakang.
    //
    // Data baru akan ditambahkan di posisi rear.
    private Node rear;

    // Menyimpan jumlah permintaan dalam antrean.
    private int size;

    // ======================================================
    // 3. CONSTRUCTOR
    // ======================================================
    public RequestQueue() {

        // Awalnya antrean kosong.
        front = null;

        // Belum ada node paling belakang.
        rear = null;

        // Jumlah data masih nol.
        size = 0;
    }

    // ======================================================
    // 4. METHOD CEK KOSONG
    // ======================================================
    // Menghasilkan true jika antrean kosong.
    public boolean isEmpty() {

        return front == null;
    }

    // ======================================================
    // 5. METHOD MENGHITUNG JUMLAH DATA
    // ======================================================
    public int getSize() {

        return size;
    }

    // ======================================================
    // 6. METHOD ENQUEUE
    // ======================================================
    // Enqueue digunakan untuk memasukkan data
    // ke bagian belakang antrean.
    //
    // Kompleksitas waktu: O(1).
    public void enqueue(Request request) {

        // Tidak boleh memasukkan objek kosong.
        if (request == null) {

            System.out.println("Permintaan tidak valid!");
            return;
        }

        // Membuat node baru yang berisi Request.
        Node nodeBaru = new Node(request);

        // Jika Queue kosong,
        // node baru menjadi front sekaligus rear.
        if (isEmpty()) {

            front = nodeBaru;
            rear = nodeBaru;

        } else {

            // Node terakhir menunjuk ke node baru.
            rear.next = nodeBaru;

            // Memperbarui posisi rear.
            rear = nodeBaru;
        }

        // Menambah jumlah data.
        size++;

        System.out.println("Permintaan berhasil masuk antrean!");
    }

    // ======================================================
    // 7. METHOD DEQUEUE
    // ======================================================
    // Dequeue digunakan untuk mengambil dan menghapus
    // data yang berada paling depan.
    //
    // Kompleksitas waktu: O(1).
    //
    // Return Request berarti method mengembalikan
    // objek Request yang dikeluarkan dari antrean.
    public Request dequeue() {

        // Jika antrean kosong, tidak ada data yang dikeluarkan.
        if (isEmpty()) {

            System.out.println("Antrean masih kosong!");

            return null;
        }

        // Menyimpan data paling depan.
        Request requestKeluar = front.data;

        // Memindahkan front ke node berikutnya.
        front = front.next;

        // Mengurangi jumlah data.
        size--;

        // Jika setelah dikeluarkan antrean menjadi kosong,
        // rear juga harus diubah menjadi null.
        if (front == null) {

            rear = null;
        }

        // Mengembalikan data yang sebelumnya berada
        // di posisi paling depan.
        return requestKeluar;
    }

    // ======================================================
    // 8. METHOD PEEK
    // ======================================================
    // Peek digunakan untuk melihat data paling depan
    // tanpa menghapusnya dari antrean.
    public Request peek() {

        if (isEmpty()) {

            return null;
        }

        // Mengembalikan data pada front.
        return front.data;
    }

    //Mengembalikan isi antrean dari depan ke belakang untuk ditampilkan di GUI
    public java.util.List<Request> keList() {
        java.util.List<Request> hasil = new java.util.ArrayList<>();
        Node current = front;
        while (current != null) {
            hasil.add(current.data);
            current = current.next;
        }
        return hasil;
    }

    // ======================================================
    // 9. METHOD MENAMPILKAN ANTREAN
    // ======================================================
    public void tampilkanAntrean() {

        // Memeriksa apakah Queue kosong.
        if (isEmpty()) {

            System.out.println("Belum ada permintaan makanan!");
            return;
        }

        System.out.println("\n===== DAFTAR ANTREAN =====");

        // current digunakan untuk menelusuri node.
        Node current = front;

        // Menelusuri dari front menuju rear.
        while (current != null) {

            // Menampilkan informasi permintaan.
            current.data.tampilkanInfo();

            System.out.println("-------------------------");

            // Berpindah ke node berikutnya.
            current = current.next;
        }

        System.out.println("Jumlah antrean: " + size);
    }
}
