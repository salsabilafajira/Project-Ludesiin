
package project.ludesiin.test;

import project.ludesiin.model.History;
import project.ludesiin.structures.ActivityStack;

// Class ini digunakan untuk menguji apakah ActivityStack berjalan dengan benar.
public class StackTest {

    public static void main(String[] args) {

        // Membuat object Stack untuk menampung riwayat aktivitas.
        ActivityStack stack = new ActivityStack();

        // Membuat tiga object History sebagai data pengujian.
        History h1 = new History(1, 1, "Pemilik menambahkan donasi", "08:00");
        History h2 = new History(2, 2, "Penerima mengajukan permintaan", "08:15");
        History h3 = new History(3, 1, "Pemilik menyetujui permintaan", "08:30");

        // Menguji PUSH: memasukkan aktivitas ke Stack.
        System.out.println("=== PENGUJIAN PUSH ===");
        stack.push(h1);
        stack.push(h2);
        stack.push(h3);

        // Menampilkan jumlah aktivitas.
        System.out.println("Jumlah aktivitas: " + stack.getSize());

        // Menampilkan seluruh aktivitas.
        stack.tampilkanSemua();

        // Menguji PEEK: melihat aktivitas paling atas tanpa menghapus.
        System.out.println("\n=== PENGUJIAN PEEK ===");
        History aktivitasTeratas = stack.peek();

        if (aktivitasTeratas != null) {
            aktivitasTeratas.tampilkanInfo();
        }

        // Menguji POP: mengambil dan menghapus aktivitas paling atas.
        System.out.println("\n=== PENGUJIAN POP ===");
        History aktivitasDiambil = stack.pop();

        if (aktivitasDiambil != null) {
            System.out.println("Aktivitas yang diambil:");
            aktivitasDiambil.tampilkanInfo();
        }

        // Menampilkan Stack setelah satu aktivitas dihapus.
        System.out.println("\n=== STACK SETELAH POP ===");
        stack.tampilkanSemua();

        // Menampilkan jumlah data setelah POP.
        System.out.println("Jumlah aktivitas sekarang: " + stack.getSize());
    }
}
