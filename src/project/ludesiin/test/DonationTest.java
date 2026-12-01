
package project.ludesiin.test;

import java.time.LocalDate;

import project.ludesiin.model.Donation;
import project.ludesiin.service.DonationService;

public class DonationTest {

    public static void main(String[] args) {

        // Membuat objek service untuk mengelola donasi.
        DonationService service = new DonationService();

        // Membuat objek donasi baru.
        // ownerId = 1 berarti ID pemilik harus sudah ada
        // di tabel users.
        Donation donasi = new Donation(
                0,
                1,
                "DON-LD-001",
                "Nasi Kotak",
                10,
                LocalDate.of(2026, 12, 10),
                "AVAILABLE"
        );

        // ==============================================
        // PENGUJIAN TAMBAH DONASI
        // ==============================================

        System.out.println("===== TEST TAMBAH DONASI =====");

        boolean berhasil = service.tambahDonasi(donasi);

        if (berhasil) {
            System.out.println("Donasi berhasil ditambahkan!");
        } else {
            System.out.println("Donasi gagal ditambahkan!");
        }

        // ==============================================
        // PENGUJIAN TAMPILKAN DONASI
        // ==============================================

        service.tampilkanSemuaDonasi();

        // ==============================================
        // PENGUJIAN CARI DONASI
        // ==============================================

        System.out.println("\n===== TEST CARI DONASI =====");

        Donation hasilCari = service.cariDonasiById(1);

        if (hasilCari != null) {
            hasilCari.tampilkanInfo();
        } else {
            System.out.println("Donasi tidak ditemukan!");
        }
    }
}
