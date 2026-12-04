//
//package view;
//
//import javax.swing.*;
//import javax.swing.table.DefaultTableModel;
//import java.awt.*;
//
//public class D__RiwayatPenerima extends javax.swing.JPanel {
//
//    // Deklarasi komponen yang digunakan pada halaman riwayat.
//    private JPanel jPanel1;
//    private JLabel labelWelcome1;
//    private JTable jTable2;
//    private JScrollPane jScrollPane2;
//
//    // Constructor halaman riwayat penerima.
//    public D__RiwayatPenerima() {
//        initComponents();
//
//        // Mengatur tampilan halaman.
//        aturLayout();
//
//        // Memuat data riwayat.
//        muatRiwayat();
//    }
//
//    // Membuat komponen utama halaman.
//    private void initComponents() {
//
//        // Membuat panel utama.
//        jPanel1 = new JPanel();
//
//        // Membuat judul halaman.
//        labelWelcome1 = new JLabel("Riwayat Pesanan");
//
//        // Membuat tabel dengan pesan ketika belum ada data.
//        jTable2 = new JTable() {
//            @Override
//            protected void paintComponent(Graphics g) {
//                super.paintComponent(g);
//
//                // Menampilkan tulisan jika tabel belum memiliki data.
//                if (getRowCount() == 0) {
//                    Graphics2D g2 = (Graphics2D) g.create();
//
//                    g2.setRenderingHint(
//                        RenderingHints.KEY_TEXT_ANTIALIASING,
//                        RenderingHints.VALUE_TEXT_ANTIALIAS_ON
//                    );
//
//                    g2.setColor(new Color(36, 107, 69));
//                    g2.setFont(new Font("SansSerif", Font.ITALIC, 14));
//
//                    String teks = "Belum ada riwayat";
//
//                    FontMetrics fm = g2.getFontMetrics();
//
//                    int x = (getWidth() - fm.stringWidth(teks)) / 2;
//                    int y = getHeight() / 2;
//
//                    g2.drawString(teks, x, y);
//                    g2.dispose();
//                }
//            }
//        };
//
//        // Membuat scroll pane untuk tabel.
//        jScrollPane2 = new JScrollPane(jTable2);
//    }
//
//    // Mengatur layout dan warna halaman.
//    private void aturLayout() {
//
//        setBackground(new Color(220, 228, 191));
//        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
//
//        // Mengatur panel utama.
//        setLayout(new BorderLayout());
//        add(jPanel1, BorderLayout.CENTER);
//
//        jPanel1.setBackground(new Color(253, 249, 241));
//        jPanel1.setBorder(
//            BorderFactory.createEmptyBorder(16, 16, 16, 16)
//        );
//
//        // Menyusun judul dan tabel.
//        jPanel1.setLayout(new BorderLayout(0, 12));
//        jPanel1.add(labelWelcome1, BorderLayout.NORTH);
//        jPanel1.add(jScrollPane2, BorderLayout.CENTER);
//
//        // Mengatur tampilan judul.
//        labelWelcome1.setFont(
//            new Font("Segoe UI", Font.BOLD, 20)
//        );
//
//        labelWelcome1.setForeground(new Color(23, 99, 61));
//
//        // Mengatur tampilan tabel.
//        jTable2.setBackground(new Color(253, 249, 241));
//        jTable2.setForeground(new Color(36, 107, 69));
//        jTable2.setSelectionBackground(new Color(234, 243, 220));
//        jTable2.setSelectionForeground(new Color(23, 92, 59));
//        jTable2.setFillsViewportHeight(true);
//        jTable2.setRowHeight(28);
//
//        // Mengatur tampilan header tabel.
//        jTable2.getTableHeader().setBackground(
//            new Color(220, 228, 191)
//        );
//
//        jTable2.getTableHeader().setForeground(
//            new Color(23, 99, 61)
//        );
//
//        jTable2.getTableHeader().setFont(
//            new Font("Segoe UI", Font.BOLD, 12)
//        );
//
//        jTable2.getTableHeader().setReorderingAllowed(false);
//
//        // Mengatur warna dan garis scroll pane.
//        jScrollPane2.getViewport().setBackground(
//            new Color(253, 249, 241)
//        );
//
//        jScrollPane2.setBorder(
//            BorderFactory.createLineBorder(
//                new Color(200, 210, 180)
//            )
//        );
//    }
//
//    // Membuat model tabel dengan tujuh kolom.
//    private DefaultTableModel buatModelKosong() {
//
//        return new DefaultTableModel(
//            new Object[]{
//                "No", "Tanggal", "Restoran", "Jam Ambil",
//                "Qty", "Bukti", "Batalkan"
//            },
//            0
//        ) {
//            // Mencegah isi tabel diedit secara langsung.
//            @Override
//            public boolean isCellEditable(int row, int column) {
//                return false;
//            }
//        };
//    }
//
//    // Memuat data riwayat pesanan.
//    public void muatRiwayat() {
//
//        // Untuk sementara tabel masih kosong karena
//        // koneksi dan query database belum diaktifkan.
//        DefaultTableModel model = buatModelKosong();
//
//        // Memasang model ke tabel.
//        jTable2.setModel(model);
//    }
//}

