
package project.ludesiin.test;

import project.ludesiin.model.Donation;
import project.ludesiin.structures.DonationBST;
import java.time.LocalDate;

// Class untuk menguji fungsi Binary Search Tree.
public class BSTTest {

    public static void main(String[] args) {

        // Membuat object BST untuk menyimpan data donasi.
        DonationBST bst = new DonationBST();

        // Membuat tiga object Donation dengan tanggal berbeda.
        Donation d1 = new Donation(
                1, 1, "DON-001", "Roti", 10,
                LocalDate.of(2026, 12, 10), "AVAILABLE"
        );

        Donation d2 = new Donation(
                2, 1, "DON-002", "Nasi Kotak", 15,
                LocalDate.of(2026, 12, 5), "AVAILABLE"
        );

        Donation d3 = new Donation(
                3, 2, "DON-003", "Buah", 20,
                LocalDate.of(2026, 12, 8), "AVAILABLE"
        );

        // Menguji INSERT dengan memasukkan data ke BST.
        System.out.println("=== PENGUJIAN INSERT ===");
        bst.tambah(d1);
        bst.tambah(d2);
        bst.tambah(d3);

        // Menampilkan jumlah data.
        System.out.println("Jumlah donasi: " + bst.getSize());

        // Menguji INORDER untuk menampilkan urutan tanggal.
        System.out.println("\n=== PENGUJIAN INORDER ===");
        bst.tampilkanUrutTanggal();

        // Menguji SEARCH berdasarkan ID.
        System.out.println("\n=== PENGUJIAN SEARCH ===");
        Donation hasil = bst.cariById(3);

        if (hasil != null) {
            System.out.println("Donasi ditemukan:");
            hasil.tampilkanInfo();
        } else {
            System.out.println("Donasi tidak ditemukan!");
        }

        // Menguji DELETE berdasarkan ID.
        System.out.println("\n=== PENGUJIAN DELETE ===");
        bst.hapusById(2);

        // Menampilkan data setelah penghapusan.
        System.out.println("\n=== BST SETELAH DELETE ===");
        bst.tampilkanUrutTanggal();

        // Menampilkan jumlah data terakhir.
        System.out.println("Jumlah donasi sekarang: " + bst.getSize());
    }
}
