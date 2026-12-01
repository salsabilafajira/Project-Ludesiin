
package project.ludesiin.test;

import project.ludesiin.service.DonationStructureService;
import project.ludesiin.model.Donation;

// Class untuk menguji integrasi database dengan tiga struktur data.
public class DonationStructureTest {

    public static void main(String[] args) {

        // Membuat object service integrasi.
        DonationStructureService service = new DonationStructureService();

        // Mengambil data donasi dari MySQL dan memasukkannya ke struktur data.
        boolean berhasil = service.muatDataDonasi();

        // Jika proses pemuatan gagal, hentikan pengujian.
        if (!berhasil) {
            System.out.println("Pengujian integrasi gagal!");
            return;
        }

        // ==========================================
        // PENGUJIAN 1: LINKED LIST
        // ==========================================

        System.out.println("\n=== DATA DONASI DALAM LINKED LIST ===");

        service.getLinkedList().tampilkanSemua();

        // ==========================================
        // PENGUJIAN 2: HASH TABLE
        // ==========================================

        System.out.println("\n=== DATA DONASI DALAM HASH TABLE ===");

        service.getHashTable().tampilkanSemua();

        // ==========================================
        // PENGUJIAN 3: BST
        // ==========================================

        System.out.println("\n=== DATA DONASI DALAM BST ===");

        service.getBST().tampilkanUrutTanggal();

        // ==========================================
        // PENGUJIAN 4: SEARCH HASH TABLE
        // ==========================================

        System.out.println("\n=== PENCARIAN DONASI ===");

        // Ganti kode ini dengan kode donasi yang benar-benar ada di database.
        String kodeDonasi = "DON-001";

        Donation hasil = service.getHashTable().cari(kodeDonasi);

        if (hasil != null) {
            System.out.println("Donasi berhasil ditemukan!");
            hasil.tampilkanInfo();
        } else {
            System.out.println("Donasi dengan kode " + kodeDonasi + " tidak ditemukan.");
        }
    }
}
