package project.ludesiin.structures;

import project.ludesiin.model.History;

// Class ActivityStack merupakan implementasi struktur data Stack.
// Stack menggunakan prinsip LIFO (Last In First Out).
public class ActivityStack {

    // Inner class Node digunakan sebagai tempat menyimpan satu data History.
    private class Node {

        // Data aktivitas yang disimpan pada node.
        History data;

        // Referensi menuju node berikutnya.
        Node next;

        // Constructor untuk mengisi data dan referensi node.
        Node(History data) {
            this.data = data;
            this.next = null;
        }
    }

    // top menunjuk node yang berada paling atas dalam Stack.
    private Node top;

    // size menyimpan jumlah aktivitas yang tersimpan.
    private int size;

    // Constructor Stack: awalnya belum memiliki data.
    public ActivityStack() {
        top = null;
        size = 0;
    }

    // Mengecek apakah Stack kosong.
    public boolean isEmpty() {
        return top == null;
    }

    // Mengembalikan jumlah data dalam Stack.
    public int getSize() {
        return size;
    }

    // PUSH: menambahkan aktivitas baru ke posisi paling atas.
    public void push(History history) {

        // Mencegah data kosong dimasukkan ke Stack.
        if (history == null) {
            System.out.println("Aktivitas tidak boleh kosong!");
            return;
        }

        // Membuat node baru yang berisi aktivitas.
        Node newNode = new Node(history);

        // Node baru menunjuk ke node yang sebelumnya berada paling atas.
        newNode.next = top;

        // Posisi top dipindahkan ke node yang baru dibuat.
        top = newNode;

        // Jumlah data bertambah satu.
        size++;

        System.out.println("Aktivitas berhasil ditambahkan ke Stack.");
    }

    // POP: mengambil sekaligus menghapus aktivitas paling atas.
    public History pop() {

        // Stack kosong berarti tidak ada data yang bisa diambil.
        if (isEmpty()) {
            System.out.println("Stack masih kosong!");
            return null;
        }

        // Menyimpan data dari node paling atas sebelum dihapus.
        History history = top.data;

        // Memindahkan top ke node berikutnya.
        top = top.next;

        // Jumlah data berkurang satu.
        size--;

        // Mengembalikan aktivitas yang tadi diambil.
        return history;
    }

    // PEEK: melihat aktivitas paling atas tanpa menghapusnya.
    public History peek() {

        // Jika Stack kosong, tidak ada aktivitas paling atas.
        if (isEmpty()) {
            System.out.println("Stack masih kosong!");
            return null;
        }

        // Mengembalikan data paling atas tanpa mengubah Stack.
        return top.data;
    }

    public java.util.List<History> keList() {
        java.util.List<History> hasil = new java.util.ArrayList<>();
        Node current = top;
        while (current != null) {
            hasil.add(current.data);
            current = current.next;
        }
        return hasil;
    }

    // Menampilkan seluruh aktivitas dari yang terbaru ke terlama.
    public void tampilkanSemua() {

        // Mengecek apakah Stack tidak memiliki data.
        if (isEmpty()) {
            System.out.println("Belum ada riwayat aktivitas.");
            return;
        }

        // Membuat variabel bantu untuk menelusuri node.
        Node current = top;

        System.out.println("\n=== RIWAYAT AKTIVITAS LUDESIIN ===");

        // Menelusuri seluruh node sampai mencapai null.
        while (current != null) {

            // Menampilkan informasi aktivitas pada node saat ini.
            current.data.tampilkanInfo();

            // Berpindah ke node berikutnya.
            current = current.next;
        }
    }
}
