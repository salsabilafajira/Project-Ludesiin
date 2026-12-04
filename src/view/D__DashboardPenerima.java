/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

/**
 *
 * @author Lenovo Thinkpad
 */
import java.util.ArrayList;
import java.util.List;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Color;
import java.awt.Component;
import javax.swing.JPanel;
import javax.swing.BorderFactory;
import javax.swing.Box;
import project.ludesiin.model.User;

public class D__DashboardPenerima extends javax.swing.JPanel {

    /**
     * Creates new form D__DashboardPenerima
     */
    public D__DashboardPenerima() {
        initComponents();

        // Mengatur ulang susunan komponen Dashboard.
        setupResponsiveDashboard();

        // Tombol ? pada kartu makanan pertama
        jButton1.addActionListener(e -> bukaPopupContoh());

        // Tombol ? pada kartu makanan kedua
        jButton3.addActionListener(e -> bukaPopupContoh());
    }

    public D__DashboardPenerima(User pengguna) {
        this();
        if (pengguna != null) {
            labelWelcome2.setText("Haloo, " + pengguna.getName() + "!");
        }
    }

    // =====================================================
    // MEMBUKA POP UP DETAIL MAKANAN
    // =====================================================
    private void bukaPopupContoh() {

        // Mengambil halaman utama yang sedang menampilkan Dashboard
        java.awt.Window window
                = javax.swing.SwingUtilities.getWindowAncestor(this);

        // Memastikan pemilik popup adalah JFrame
        if (window instanceof java.awt.Frame) {

            // Membuka popup detail makanan
            D__PopUpDetailMakanan popup
                    = new D__PopUpDetailMakanan(
                            (java.awt.Frame) window, true);

            // Menempatkan popup di tengah halaman
            popup.setLocationRelativeTo(window);

            // Menampilkan popup
            popup.setVisible(true);
        }
    }

    // =====================================================
    // MENGATUR TAMPILAN DASHBOARD AGAR RESPONSIF
    // =====================================================
    private void setupResponsiveDashboard() {

        Color krem = new Color(253, 249, 241);
        Color hijauMuda = new Color(220, 228, 191);

        removeAll();
        setBackground(krem);
        setLayout(new BorderLayout(0, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // =================================================
        // 1. JUDUL DAN SUBTITLE
        // =================================================
        labelWelcome2.setFont(new java.awt.Font(
                "SansSerif", java.awt.Font.BOLD, 26));
        labelSubtitle.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.PLAIN, 16));

        labelWelcome2.setAlignmentX(Component.LEFT_ALIGNMENT);
        labelSubtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel judulPanel = new JPanel();
        judulPanel.setLayout(new javax.swing.BoxLayout(
                judulPanel, javax.swing.BoxLayout.Y_AXIS));
        judulPanel.setOpaque(false);
        judulPanel.add(labelWelcome2);
        judulPanel.add(Box.createVerticalStrut(6));
        judulPanel.add(labelSubtitle);

        // =================================================
        // 2. BANNER
        // =================================================
        jPanel1.removeAll();
        jPanel1.setLayout(new BorderLayout());
        jPanel1.setBackground(hijauMuda);
        jPanel1.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));
        jPanel1.setPreferredSize(new Dimension(0, 48));

        labelSubtitle1.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.BOLD, 15));
        jPanel1.add(labelSubtitle1, BorderLayout.WEST);

        // Judul dan banner digabung di bagian atas halaman.
        JPanel bagianAtas = new JPanel(new BorderLayout(0, 15));
        bagianAtas.setOpaque(false);
        bagianAtas.add(judulPanel, BorderLayout.NORTH);
        bagianAtas.add(jPanel1, BorderLayout.CENTER);

        // =================================================
        // 3. KARTU MAKANAN (isi kartu disusun ulang agar simetris)
        // =================================================
        susunKartu(jPanel3, jLabel2, labelWelcome1, labelSubtitle2,
                labelSubtitle4, labelSubtitle6, jButton1);

        susunKartu(jPanel4, jLabel3, labelWelcome3, labelSubtitle3,
                labelSubtitle5, labelSubtitle7, jButton3);

        // Dua kartu dibagi rata: tiap kartu berada di tengah setengah halaman.
        jPanel2.removeAll();
        jPanel2.setLayout(new java.awt.GridBagLayout());
        jPanel2.setBackground(krem);

        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.anchor = java.awt.GridBagConstraints.NORTH;
        gbc.insets = new java.awt.Insets(15, 10, 15, 10);

        gbc.gridx = 0;
        jPanel2.add(jPanel3, gbc);

        gbc.gridx = 1;
        jPanel2.add(jPanel4, gbc);

        // =================================================
        // 4. SCROLL PANE
        // =================================================
        jScrollPane1.setViewportView(jPanel2);
        jScrollPane1.setHorizontalScrollBarPolicy(
                javax.swing.JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(
                javax.swing.JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        jScrollPane1.setBorder(BorderFactory.createEmptyBorder());
        jScrollPane1.getViewport().setBackground(krem);

        // =================================================
        // 5. MENYUSUN HALAMAN
        // =================================================
        add(bagianAtas, BorderLayout.NORTH);
        add(jScrollPane1, BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    // =====================================================
    // MENYUSUN ISI SATU KARTU MAKANAN
    // =====================================================
    // Susunan kartu: foto di tengah atas, lalu nama, restoran,
    // kategori, dan jumlah rata kiri, dengan tombol "?" di kanan bawah.
    private void susunKartu(JPanel kartu,
            javax.swing.JLabel foto,
            javax.swing.JLabel nama,
            javax.swing.JLabel resto,
            javax.swing.JLabel kategori,
            javax.swing.JLabel jumlah,
            javax.swing.JButton tombol) {

        kartu.removeAll();
        kartu.setLayout(new BorderLayout(0, 12));
        kartu.setBackground(Color.WHITE);
        kartu.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        kartu.setPreferredSize(new Dimension(235, 295));

        // Foto: ukuran tetap, ditaruh tepat di tengah kartu.
        foto.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        foto.setPreferredSize(new Dimension(180, 130));

        JPanel fotoWrap = new JPanel(new java.awt.FlowLayout(
                java.awt.FlowLayout.CENTER, 0, 0));
        fotoWrap.setOpaque(false);
        fotoWrap.add(foto);

        // Ukuran tulisan dibesarkan.
        nama.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 18));
        resto.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        kategori.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        jumlah.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));

        nama.setAlignmentX(Component.LEFT_ALIGNMENT);
        resto.setAlignmentX(Component.LEFT_ALIGNMENT);
        kategori.setAlignmentX(Component.LEFT_ALIGNMENT);
        jumlah.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel teks = new JPanel();
        teks.setLayout(new javax.swing.BoxLayout(
                teks, javax.swing.BoxLayout.Y_AXIS));
        teks.setOpaque(false);
        teks.add(nama);
        teks.add(Box.createVerticalStrut(6));
        teks.add(resto);
        teks.add(Box.createVerticalStrut(3));
        teks.add(kategori);
        teks.add(Box.createVerticalStrut(6));
        teks.add(jumlah);

        // Tombol "?" di kanan bawah.
        tombol.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        tombol.setPreferredSize(new Dimension(46, 40));

        JPanel tombolWrap = new JPanel(new BorderLayout());
        tombolWrap.setOpaque(false);
        tombolWrap.add(tombol, BorderLayout.SOUTH);

        JPanel info = new JPanel(new BorderLayout(10, 0));
        info.setOpaque(false);
        info.add(teks, BorderLayout.CENTER);
        info.add(tombolWrap, BorderLayout.EAST);

        kartu.add(fotoWrap, BorderLayout.NORTH);
        kartu.add(info, BorderLayout.CENTER);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        labelSubtitle = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        labelSubtitle1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        labelWelcome1 = new javax.swing.JLabel();
        labelSubtitle2 = new javax.swing.JLabel();
        labelSubtitle4 = new javax.swing.JLabel();
        labelSubtitle6 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        labelWelcome3 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        labelSubtitle3 = new javax.swing.JLabel();
        labelSubtitle5 = new javax.swing.JLabel();
        labelSubtitle7 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        labelWelcome2 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(253, 249, 241));

        labelSubtitle.setForeground(new java.awt.Color(102, 102, 102));
        labelSubtitle.setText("Yuk tampung makanannya!");
        labelSubtitle.setAlignmentY(0.0F);

        jPanel1.setBackground(new java.awt.Color(220, 228, 191));

        labelSubtitle1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        labelSubtitle1.setForeground(new java.awt.Color(23, 99, 61));
        labelSubtitle1.setText("Mau pilih yang mana nichh ^^");
        labelSubtitle1.setAlignmentY(0.0F);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labelSubtitle1, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(193, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labelSubtitle1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(253, 249, 241));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setBackground(new java.awt.Color(23, 99, 61));
        jLabel2.setForeground(new java.awt.Color(23, 99, 61));
        jLabel2.setText("Foto makanan");
        jLabel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        labelWelcome1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        labelWelcome1.setForeground(new java.awt.Color(23, 99, 61));
        labelWelcome1.setText("Nasi kotak");

        labelSubtitle2.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        labelSubtitle2.setText("Resto A");
        labelSubtitle2.setAlignmentY(0.0F);

        labelSubtitle4.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        labelSubtitle4.setText("Makanan Berat");
        labelSubtitle4.setAlignmentY(0.0F);

        labelSubtitle6.setBackground(new java.awt.Color(220, 228, 191));
        labelSubtitle6.setFont(new java.awt.Font("Segoe UI", 1, 10)); // NOI18N
        labelSubtitle6.setForeground(new java.awt.Color(23, 99, 61));
        labelSubtitle6.setText("10 porsi");
        labelSubtitle6.setAlignmentY(0.0F);

        jButton1.setBackground(new java.awt.Color(220, 228, 191));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(23, 99, 61));
        jButton1.setText("?");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labelWelcome1)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(labelSubtitle4, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(labelSubtitle2, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(labelSubtitle6, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(labelWelcome1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(labelSubtitle2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(labelSubtitle4))
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelSubtitle6)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        labelWelcome3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        labelWelcome3.setForeground(new java.awt.Color(23, 99, 61));
        labelWelcome3.setText("Roti");

        jLabel3.setBackground(new java.awt.Color(23, 99, 61));
        jLabel3.setForeground(new java.awt.Color(23, 99, 61));
        jLabel3.setText("Foto makanan");
        jLabel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        labelSubtitle3.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        labelSubtitle3.setText("Resto B");
        labelSubtitle3.setAlignmentY(0.0F);

        labelSubtitle5.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        labelSubtitle5.setText("Snack");
        labelSubtitle5.setAlignmentY(0.0F);

        labelSubtitle7.setBackground(new java.awt.Color(220, 228, 191));
        labelSubtitle7.setFont(new java.awt.Font("Segoe UI", 1, 10)); // NOI18N
        labelSubtitle7.setForeground(new java.awt.Color(23, 99, 61));
        labelSubtitle7.setText("5 buah");
        labelSubtitle7.setAlignmentY(0.0F);

        jButton3.setBackground(new java.awt.Color(220, 228, 191));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton3.setForeground(new java.awt.Color(23, 99, 61));
        jButton3.setText("?");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(labelSubtitle7, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labelWelcome3)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(labelSubtitle3, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(labelSubtitle5, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(labelWelcome3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(labelSubtitle3)
                        .addGap(12, 12, 12)
                        .addComponent(labelSubtitle5))
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelSubtitle7)
                .addContainerGap(11, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 39, Short.MAX_VALUE)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(81, 81, 81))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(81, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(jPanel2);

        labelWelcome2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        labelWelcome2.setForeground(new java.awt.Color(23, 99, 61));
        labelWelcome2.setText("Haloo, Nama Pengguna!");
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 397, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelWelcome2)
                    .addComponent(labelSubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(labelWelcome2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelSubtitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel labelSubtitle;
    private javax.swing.JLabel labelSubtitle1;
    private javax.swing.JLabel labelSubtitle2;
    private javax.swing.JLabel labelSubtitle3;
    private javax.swing.JLabel labelSubtitle4;
    private javax.swing.JLabel labelSubtitle5;
    private javax.swing.JLabel labelSubtitle6;
    private javax.swing.JLabel labelSubtitle7;
    private javax.swing.JLabel labelWelcome1;
    private javax.swing.JLabel labelWelcome2;
    private javax.swing.JLabel labelWelcome3;
    // End of variables declaration//GEN-END:variables
}
