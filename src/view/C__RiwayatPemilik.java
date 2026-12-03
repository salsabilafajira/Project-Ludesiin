/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

/**
 *
 * @author Lenovo Thinkpad
 */
import project.ludesiin.model.User;
import project.ludesiin.database.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class C__RiwayatPemilik extends javax.swing.JPanel {

    /**
     * Creates new form C__RiwayatPemilik
     */
    // Menyimpan data pengguna yang sedang login.
    private User pengguna;

// Constructor tanpa data pengguna.
    public C__RiwayatPemilik() {
        this(null);
    }

// Constructor dengan data pengguna.
    public C__RiwayatPemilik(User pengguna) {
        initComponents();
        aturLayout();
        // Menyimpan identitas pemilik resto.
        this.pengguna = pengguna;

        // Mengambil data riwayat donasi.
        muatRiwayat();
    }

// Menyusun ulang layout agar judul dan tabel memenuhi area konten
  // Menyusun ulang layout agar judul dan tabel memenuhi area konten
// Menyusun ulang layout agar judul dan tabel memenuhi area konten
private void aturLayout() {
    setBackground(new java.awt.Color(220, 228, 191));
    setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));
    removeAll();
    setLayout(new java.awt.BorderLayout());
    add(jPanel1, java.awt.BorderLayout.CENTER);

    jPanel1.removeAll();
    jPanel1.setPreferredSize(null);
    jPanel1.setLayout(new java.awt.BorderLayout(0, 12));
    jPanel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));
    jPanel1.add(labelWelcome1, java.awt.BorderLayout.NORTH);

    // Ganti jTable2 dengan tabel yang bisa menggambar teks "belum ada riwayat"
    jTable2 = new javax.swing.JTable() {
        @Override
        protected void paintComponent(java.awt.Graphics g) {
            super.paintComponent(g);

            // Gambar tulisan hanya jika tabel tidak punya baris data
            if (getRowCount() == 0) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
                g2.setRenderingHint(java.awt.RenderingHints.KEY_TEXT_ANTIALIASING,
                        java.awt.RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                g2.setColor(new java.awt.Color(36, 107, 69));
                g2.setFont(new java.awt.Font("SansSerif", java.awt.Font.ITALIC, 14));

                String teks = "Belum ada riwayat";
                java.awt.FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(teks)) / 2;

                // Posisi vertikal: di tengah area yang terlihat
                int y = (getParent() != null ? getParent().getHeight() : getHeight()) / 2;
                g2.drawString(teks, x, y);
                g2.dispose();
            }
        }
    };
    jTable2.setBackground(new java.awt.Color(253, 249, 241));
    jTable2.setForeground(new java.awt.Color(36, 107, 69));
    jTable2.setSelectionBackground(new java.awt.Color(234, 243, 220));
    jTable2.setSelectionForeground(new java.awt.Color(23, 92, 59));
    jTable2.setFillsViewportHeight(true); // supaya area kosong ikut digambar
    jTable2.setModel(buatModelKosong());
    jScrollPane2.setViewportView(jTable2);

    jPanel1.add(jScrollPane2, java.awt.BorderLayout.CENTER);

    jScrollPane2.getViewport().setBackground(new java.awt.Color(253, 249, 241));
    jScrollPane2.setBorder(javax.swing.BorderFactory.createLineBorder(
            new java.awt.Color(200, 210, 180)));

    jTable2.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
    jTable2.setRowHeight(28);

    revalidate();
    repaint();
}

// Model tabel tanpa baris, dengan enam kolom yang sama seperti data riwayat.
private DefaultTableModel buatModelKosong() {
    return new DefaultTableModel(
            new Object[]{"No", "Tanggal", "Nama Makanan", "Kategori", "Qty", "Status"}, 0
    );
}

// Method untuk mengambil data donasi dari database.
    
public void muatRiwayat() {

        // Memastikan data pengguna tersedia.
        if (pengguna == null) {
            return;
        }

        // Membuat model tabel dengan enam kolom sesuai desain GUI.
        DefaultTableModel model = new DefaultTableModel(
                new Object[]{
                    "No",
                    "Tanggal",
                    "Nama Makanan",
                    "Kategori",
                    "Qty",
                    "Status"
                }, 0
        );

        // Query untuk mengambil donasi milik pengguna yang sedang login.
        String sql = "SELECT created_at, food_name, quantity, status "
                + "FROM donations "
                + "WHERE owner_id = ? "
                + "ORDER BY created_at DESC";

        try (
                // Membuka koneksi database.
                Connection conn = DatabaseConnection.getConnection(); // Menyiapkan query SQL.
                 PreparedStatement ps = conn.prepareStatement(sql)) {

            // Mengisi parameter owner_id berdasarkan pengguna yang login.
            ps.setInt(1, pengguna.getId());

            // Menjalankan query.
            try (ResultSet rs = ps.executeQuery()) {

                // Nomor urut pada tabel.
                int nomor = 1;

                // Membaca setiap data donasi.
                while (rs.next()) {

                    // Mengambil tanggal donasi.
                    String tanggal = rs.getString("created_at");

                    // Mengambil nama makanan.
                    String namaMakanan = rs.getString("food_name");

                    // Mengambil jumlah makanan.
                    int jumlah = rs.getInt("quantity");

                    // Mengambil status donasi.
                    String status = rs.getString("status");

                    // Menambahkan data ke tabel.
                    model.addRow(new Object[]{
                        nomor,
                        tanggal,
                        namaMakanan,
                        "-", // Kategori belum tersedia di tabel donations.
                        jumlah,
                        status
                    });

                    nomor++;
                }
            }

            // Memasang model tabel yang sudah berisi data.
            jTable2.setModel(model);

        } catch (SQLException e) {

            // Menampilkan pesan jika pengambilan data gagal.
            JOptionPane.showMessageDialog(this,
                    "Gagal mengambil riwayat donasi: " + e.getMessage(),
                    "Kesalahan Database",
                    JOptionPane.ERROR_MESSAGE);

            e.printStackTrace();
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        labelWelcome1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();

        jPanel1.setBackground(new java.awt.Color(234, 243, 220));
        jPanel1.setPreferredSize(new java.awt.Dimension(530, 380));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        labelWelcome1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        labelWelcome1.setForeground(new java.awt.Color(36, 107, 69));
        labelWelcome1.setText("Mau ngintip riwayat dulu ^^");
        jPanel1.add(labelWelcome1, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 21, -1, -1));

        jTable2.setBackground(new java.awt.Color(253, 249, 241));
        jTable2.setForeground(new java.awt.Color(36, 107, 69));
        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "No", "Tanggal", "Nama ", "Kategori", "Qty", "Foto", "Edit", "Hapus"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Integer.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jTable2.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        jTable2.setIntercellSpacing(new java.awt.Dimension(1, 1));
        jTable2.setSelectionBackground(new java.awt.Color(234, 243, 220));
        jTable2.setSelectionForeground(new java.awt.Color(23, 92, 59));
        jTable2.setShowHorizontalLines(true);
        jTable2.setShowVerticalLines(true);
        jScrollPane2.setViewportView(jTable2);

        jPanel1.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 600, 340));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 625, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 403, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable2;
    private javax.swing.JLabel labelWelcome1;
    // End of variables declaration//GEN-END:variables
}
