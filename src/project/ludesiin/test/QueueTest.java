//
//package project.ludesiin.test;
//
//// Mengimpor model Request.
//import project.ludesiin.model.Request;
//
//// Mengimpor implementasi Queue.
//import project.ludesiin.structures.RequestQueue;
//
//// ==========================================================
//// CLASS QUEUETEST
//// ==========================================================
//
//public class QueueTest {
//
//    public static void main(String[] args) {
//
//        // Membuat objek Queue.
//        RequestQueue antrean = new RequestQueue();
//
//
//        // ==============================================
//        // 1. MEMBUAT DATA PERMINTAAN
//        // ==============================================
//
//        // Permintaan pertama dari penerima dengan ID 101.
//        Request request1 = new Request(
//                1, 1, 101, 2, "WAITING"
//        );
//
//        // Permintaan kedua dari penerima dengan ID 102.
//        Request request2 = new Request(
//                2, 2, 102, 3, "WAITING"
//        );
//
//        // Permintaan ketiga dari penerima dengan ID 103.
//        Request request3 = new Request(
//                3, 3, 103, 1, "WAITING"
//        );
//
//
//        // ==============================================
//        // 2. TEST ENQUEUE
//        // ==============================================
//
//        System.out.println("===== TEST ENQUEUE =====");
//
//        // Memasukkan permintaan sesuai urutan kedatangan.
//        antrean.enqueue(request1);
//        antrean.enqueue(request2);
//        antrean.enqueue(request3);
//
//
//        // ==============================================
//        // 3. TEST TAMPILKAN ANTREAN
//        // ==============================================
//
//        System.out.println("\n===== ISI ANTREAN =====");
//
//        antrean.tampilkanAntrean();
//
//
//        // ==============================================
//        // 4. TEST PEEK
//        // ==============================================
//
//        System.out.println("\n===== TEST PEEK =====");
//
//        Request palingDepan = antrean.peek();
//
//        if (palingDepan != null) {
//
//            System.out.println("Permintaan paling depan:");
//
//            palingDepan.tampilkanInfo();
//        }
//
//
//        // ==============================================
//        // 5. TEST DEQUEUE
//        // ==============================================
//
//        System.out.println("\n===== TEST DEQUEUE =====");
//
//        // Mengeluarkan permintaan pertama.
//        Request requestKeluar = antrean.dequeue();
//
//        if (requestKeluar != null) {
//
//            System.out.println("Permintaan yang diproses:");
//
//            requestKeluar.tampilkanInfo();
//        }
//
//
//        // ==============================================
//        // 6. TEST ANTREAN SETELAH DEQUEUE
//        // ==============================================
//
//        System.out.println("\n===== ANTREAN SETELAH DEQUEUE =====");
//
//        antrean.tampilkanAntrean();
//
//
//        // ==============================================
//        // 7. TEST JUMLAH ANTREAN
//        // ==============================================
//
//        System.out.println("\n===== JUMLAH ANTREAN =====");
//
//        System.out.println(
//                "Jumlah permintaan: " + antrean.getSize()
//        );
//    }
//}
