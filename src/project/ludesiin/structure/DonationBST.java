package project.ludesiin.structures;

import project.ludesiin.model.Donation;
import java.time.LocalDate;

// Class DonationBST merupakan implementasi Binary Search Tree.
// BST digunakan untuk menyimpan dan mengurutkan donasi berdasarkan tanggal kedaluwarsa.
public class DonationBST {

    // Inner class Node merupakan satu simpul dalam Binary Search Tree.
    private class Node {

        // Menyimpan object Donation pada setiap simpul.
        Donation data;

        // Referensi menuju anak kiri.
        Node left;

        // Referensi menuju anak kanan.
        Node right;

        // Constructor untuk membuat node baru.
        Node(Donation data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    // root merupakan akar atau simpul paling atas dalam BST.
    private Node root;

    // Menyimpan jumlah donasi yang ada dalam BST.
    private int size;

    // Constructor: BST awalnya kosong.
    public DonationBST() {
        root = null;
        size = 0;
    }

    // Mengecek apakah BST kosong.
    public boolean isEmpty() {
        return root == null;
    }

    // Mengembalikan jumlah donasi dalam BST.
    public int getSize() {
        return size;
    }

    // INSERT: menambahkan donasi ke dalam BST.
    public void tambah(Donation donation) {

        // Mencegah data kosong dimasukkan.
        if (donation == null || donation.getExpiryDate() == null) {
            System.out.println("Data donasi atau tanggal kedaluwarsa tidak valid!");
            return;
        }

        // Memanggil method rekursif untuk memasukkan data.
        root = tambahRekursif(root, donation);
    }

    // Method rekursif untuk mencari posisi penyisipan data.
    private Node tambahRekursif(Node current, Donation donation) {

        // Jika posisi saat ini kosong, buat node baru.
        if (current == null) {
            size++;
            System.out.println("Donasi berhasil ditambahkan ke BST.");
            return new Node(donation);
        }

        // Membandingkan tanggal kedaluwarsa donasi baru dengan node saat ini.
        int perbandingan = donation.getExpiryDate()
                .compareTo(current.data.getExpiryDate());

        // Jika tanggal baru lebih awal, masuk ke subtree kiri.
        if (perbandingan < 0) {
            current.left = tambahRekursif(current.left, donation);
        } // Jika tanggal baru sama atau lebih akhir, masuk ke subtree kanan.
        else {
            current.right = tambahRekursif(current.right, donation);
        }

        // Mengembalikan node agar hubungan antar-node tetap terhubung.
        return current;
    }

    // INORDER: menampilkan donasi berdasarkan tanggal paling awal.
    public void tampilkanUrutTanggal() {

        if (isEmpty()) {
            System.out.println("BST belum memiliki data donasi!");
            return;
        }

        System.out.println("\n=== DONASI BERDASARKAN TANGGAL KEDALUWARSA ===");

        // Inorder menghasilkan urutan kiri, akar, kemudian kanan.
        inorder(root);
    }

    // Method rekursif untuk melakukan traversal Inorder.
    private void inorder(Node current) {

        // Jika node kosong, hentikan penelusuran pada cabang tersebut.
        if (current == null) {
            return;
        }

        // Menelusuri subtree kiri terlebih dahulu.
        inorder(current.left);

        // Menampilkan data setelah subtree kiri selesai ditelusuri.
        current.data.tampilkanInfo();

        // Melanjutkan penelusuran ke subtree kanan.
        inorder(current.right);
    }

    // SEARCH: mencari donasi berdasarkan ID.
    public Donation cariById(int id) {

        // Memulai pencarian dari root.
        return cariByIdRekursif(root, id);
    }

    // Method rekursif untuk mencari ID donasi.
    private Donation cariByIdRekursif(Node current, int id) {

        // Jika node kosong, data tidak ditemukan.
        if (current == null) {
            return null;
        }

        // Jika ID pada node saat ini sesuai, kembalikan datanya.
        if (current.data.getId() == id) {
            return current.data;
        }

        // Cari pada subtree kiri.
        Donation hasilKiri = cariByIdRekursif(current.left, id);

        // Jika ditemukan di kiri, langsung kembalikan hasilnya.
        if (hasilKiri != null) {
            return hasilKiri;
        }

        // Jika tidak ditemukan di kiri, lanjut cari di kanan.
        return cariByIdRekursif(current.right, id);
    }

    // DELETE: menghapus donasi berdasarkan ID.
    public boolean hapusById(int id) {

        // Cek terlebih dahulu apakah ID memang ada.
        Donation ditemukan = cariById(id);

        if (ditemukan == null) {
            System.out.println("Donasi dengan ID tersebut tidak ditemukan!");
            return false;
        }

        // Hapus berdasarkan tanggal kedaluwarsa.
        root = hapusRekursif(root, ditemukan.getExpiryDate(), id);

        // Jumlah data dikurangi satu.
        size--;

        System.out.println("Donasi berhasil dihapus dari BST.");
        return true;
    }

    // Method rekursif untuk menghapus node.
    private Node hapusRekursif(Node current, LocalDate tanggal, int id) {

        // Jika node kosong, kembalikan null.
        if (current == null) {
            return null;
        }

        // Membandingkan tanggal untuk mencari posisi node.
        int perbandingan = tanggal.compareTo(current.data.getExpiryDate());

        if (perbandingan < 0) {
            current.left = hapusRekursif(current.left, tanggal, id);
        } else if (perbandingan > 0) {
            current.right = hapusRekursif(current.right, tanggal, id);
        } else {

            // Tanggal sama, tetapi mungkin ada beberapa donasi dengan tanggal sama.
            if (current.data.getId() != id) {
                current.right = hapusRekursif(current.right, tanggal, id);
                return current;
            }

            // Kasus 1: node tidak memiliki anak kiri.
            if (current.left == null) {
                return current.right;
            }

            // Kasus 2: node tidak memiliki anak kanan.
            if (current.right == null) {
                return current.left;
            }

            // Kasus 3: node memiliki dua anak.
            // Cari node dengan tanggal terkecil pada subtree kanan.
            Node penerus = cariNodeTerkecil(current.right);

            // Ganti data node yang akan dihapus dengan data penerus.
            current.data = penerus.data;

            // Hapus node penerus dari subtree kanan.
            current.right = hapusRekursif(
                    current.right,
                    penerus.data.getExpiryDate(),
                    penerus.data.getId()
            );
        }

        return current;
    }

    // Mencari node dengan nilai tanggal terkecil pada suatu subtree.
    private Node cariNodeTerkecil(Node current) {

        // Selama masih ada anak kiri, terus bergerak ke kiri.
        while (current.left != null) {
            current = current.left;
        }

        // Node paling kiri merupakan tanggal paling awal.
        return current;
    }

    // Mengembalikan donasi terurut dari expired paling dekat (inorder).
    public java.util.List<Donation> keListUrut() {
        java.util.List<Donation> hasil = new java.util.ArrayList<>();
        isiInorder(root, hasil);
        return hasil;
    }

    private void isiInorder(Node current, java.util.List<Donation> hasil) {
        if (current == null) {
            return;
        }
        isiInorder(current.left, hasil);
        hasil.add(current.data);
        isiInorder(current.right, hasil);
    }
}
