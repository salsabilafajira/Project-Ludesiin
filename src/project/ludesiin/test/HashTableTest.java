
package project.ludesiin.test;

import java.time.LocalDate;

import project.ludesiin.model.Donation;
import project.ludesiin.structures.DonationHashTable;

public class HashTableTest {

    public static void main(String[] args) {

        // Membuat objek Hash Table.
        DonationHashTable hashTable = new DonationHashTable();

        // Membuat beberapa objek donasi.
        Donation donasi1 = new Donation(
                1, 1, "DON-001",
                "Nasi Kotak", 10,
                LocalDate.of(2026, 12, 10),
                "AVAILABLE"
        );

        Donation donasi2 = new Donation(
                2, 1, "DON-002",
                "Roti", 20,
                LocalDate.of(2026, 12, 11),
                "AVAILABLE"
        );

        Donation donasi3 = new Donation(
                3, 1, "DON-003",
                "Susu Kotak", 15,
                LocalDate.of(2026, 12, 12),
                "AVAILABLE"
        );

        // ==============================================
        // TEST TAMBAH DATA
        // ==============================================

        System.out.println("===== TEST TAMBAH =====");

        hashTable.tambah(donasi1);
        hashTable.tambah(donasi2);
        hashTable.tambah(donasi3);

        // ==============================================
        // TEST TAMPILKAN HASH TABLE
        // ==============================================

        hashTable.tampilkanSemua();

        // ==============================================
        // TEST CARI DATA
        // ==============================================

        System.out.println("\n===== TEST CARI =====");

        Donation hasilCari = hashTable.cari("DON-002");

        if (hasilCari != null) {

            System.out.println("Donasi ditemukan!");

            hasilCari.tampilkanInfo();

        } else {

            System.out.println("Donasi tidak ditemukan!");
        }

        // ==============================================
        // TEST UBAH DATA
        // ==============================================

        System.out.println("\n===== TEST UBAH =====");

        Donation donasiBaru = new Donation(
                2, 1, "DON-002",
                "Roti Cokelat", 25,
                LocalDate.of(2026, 12, 15),
                "AVAILABLE"
        );

        boolean berhasilUbah =
                hashTable.ubah("DON-002", donasiBaru);

        System.out.println(
                berhasilUbah
                ? "Data berhasil diubah!"
                : "Data gagal diubah!"
        );

        // ==============================================
        // TEST HAPUS DATA
        // ==============================================

        System.out.println("\n===== TEST HAPUS =====");

        boolean berhasilHapus = hashTable.hapus("DON-001");

        System.out.println(
                berhasilHapus
                ? "Data berhasil dihapus!"
                : "Data gagal dihapus!"
        );

        // ==============================================
        // HASIL AKHIR
        // ==============================================

        System.out.println("\n===== HASH TABLE AKHIR =====");

        hashTable.tampilkanSemua();
    }
}
