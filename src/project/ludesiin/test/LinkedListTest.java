
package project.ludesiin.test;

import java.time.LocalDate;

import project.ludesiin.model.Donation;
import project.ludesiin.structures.DonationLinkedList;

public class LinkedListTest {

    public static void main(String[] args) {

        // Membuat objek Linked List.
        DonationLinkedList daftarDonasi = new DonationLinkedList();

        // Membuat tiga objek donasi untuk pengujian.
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
        // TEST TAMBAH
        // ==============================================

        System.out.println("===== TEST TAMBAH =====");

        daftarDonasi.tambah(donasi1);
        daftarDonasi.tambah(donasi2);
        daftarDonasi.tambah(donasi3);

        // ==============================================
        // TEST TAMPILKAN
        // ==============================================

        System.out.println("\n===== TEST TAMPILKAN =====");

        daftarDonasi.tampilkanSemua();

        // ==============================================
        // TEST CARI
        // ==============================================

        System.out.println("\n===== TEST CARI =====");

        Donation hasilCari = daftarDonasi.cari("DON-002");

        if (hasilCari != null) {

            System.out.println("Donasi ditemukan!");
            hasilCari.tampilkanInfo();

        } else {

            System.out.println("Donasi tidak ditemukan!");
        }

        // ==============================================
        // TEST UBAH
        // ==============================================

        System.out.println("\n===== TEST UBAH =====");

        Donation donasiBaru = new Donation(
                2, 1, "DON-002",
                "Roti Cokelat", 25,
                LocalDate.of(2026, 12, 15),
                "AVAILABLE"
        );

        boolean berhasilUbah =
                daftarDonasi.ubah("DON-002", donasiBaru);

        System.out.println(
                berhasilUbah
                ? "Donasi berhasil diubah!"
                : "Donasi gagal diubah!"
        );

        // ==============================================
        // TEST HAPUS
        // ==============================================

        System.out.println("\n===== TEST HAPUS =====");

        boolean berhasilHapus = daftarDonasi.hapus("DON-001");

        System.out.println(
                berhasilHapus
                ? "Donasi berhasil dihapus!"
                : "Donasi gagal dihapus!"
        );

        // ==============================================
        // HASIL AKHIR
        // ==============================================

        System.out.println("\n===== DATA AKHIR =====");

        daftarDonasi.tampilkanSemua();
    }
}
