/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

/**
 *
 * @author Lenovo Thinkpad
 */
public class C__DashboardPemilik_backup extends javax.swing.JPanel {

    /**
     * Creates new form PanelDashboard
     */
    private C_PemilikResto parent;          // field penyimpan frame induk

    public C__DashboardPemilik_backup(C_PemilikResto parent) {
        // Menyimpan frame utama yang membuka halaman Dashboard.
        // Field parent digunakan untuk berpindah ke halaman lain.
        this.parent = parent;

        // Memanggil seluruh komponen yang dibuat melalui NetBeans GUI Builder.
        initComponents();

        // Mengatur ulang posisi komponen agar lebih fleksibel.
        aturLayoutResponsif();
    }

// ==========================================================
// METHOD MENGATUR LAYOUT RESPONSIF
// ==========================================================
// Method ini bertugas mengatur posisi komponen Dashboard
// agar menyesuaikan ukuran panel ketika jendela diperbesar
// atau diperkecil.
//
// GridBagLayout adalah layout manager yang mengatur komponen
// menggunakan baris, kolom, dan pembagian ruang secara fleksibel.
    private void aturLayoutResponsif() {

        // Menghapus penempatan komponen dari layout sebelumnya.
        // Komponen JLabel dan JButton tetap ada sebagai objek,
        // hanya dilepas sementara dari panel.
        removeAll();

        // Mengganti AbsoluteLayout menjadi GridBagLayout.
        // Dengan demikian, komponen tidak lagi bergantung
        // pada koordinat X dan Y yang tetap.
        setLayout(new java.awt.GridBagLayout());

        // Membuat panel khusus untuk menampung tulisan dan tombol.
        // JPanel digunakan agar beberapa komponen bisa dikelompokkan.
        javax.swing.JPanel panelTeks = new javax.swing.JPanel();

        // Membuat panel transparan agar warna latar belakangnya
        // mengikuti warna halaman Dashboard.
        panelTeks.setOpaque(false);

        // BoxLayout.Y_AXIS menyusun komponen dari atas ke bawah.
        panelTeks.setLayout(
                new javax.swing.BoxLayout(
                        panelTeks,
                        javax.swing.BoxLayout.Y_AXIS
                )
        );

        // Mengatur posisi tulisan agar rata kiri.
        labelWelcome1.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        labelSubtitle.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        labelSubtitle1.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        btnDonasi.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);

        // Memasukkan judul ke panel tulisan.
        panelTeks.add(labelWelcome1);

        // Memberikan jarak vertikal antara judul dan subtitle.
        panelTeks.add(javax.swing.Box.createVerticalStrut(20));

        // Memasukkan subtitle pertama.
        panelTeks.add(labelSubtitle);

        // Memberikan jarak antara kedua subtitle.
        panelTeks.add(javax.swing.Box.createVerticalStrut(8));

        // Memasukkan subtitle kedua.
        panelTeks.add(labelSubtitle1);

        // Memberikan jarak sebelum tombol donasi.
        panelTeks.add(javax.swing.Box.createVerticalStrut(30));

        // Memasukkan tombol Mulai Donasi.
        panelTeks.add(btnDonasi);

        // Membuat objek GridBagConstraints untuk mengatur
        // posisi dan pembagian ruang panel tulisan.
        java.awt.GridBagConstraints gbcTeks
                = new java.awt.GridBagConstraints();

        // Mengatur posisi panel tulisan di sebelah kiri.
        gbcTeks.gridx = 0;
        gbcTeks.gridy = 0;

        // Memberikan ruang lebih besar untuk panel tulisan.
        gbcTeks.weightx = 0.65;
        gbcTeks.weighty = 1.0;

        // Mengatur agar panel tulisan mengisi ruang yang tersedia.
        gbcTeks.fill = java.awt.GridBagConstraints.BOTH;

        // Memberikan jarak dari tepi panel.
        gbcTeks.insets = new java.awt.Insets(20, 25, 20, 10);

        // Menambahkan panel tulisan ke Dashboard.
        add(panelTeks, gbcTeks);

        // Membuat GridBagConstraints untuk komponen logo.
        java.awt.GridBagConstraints gbcLogo
                = new java.awt.GridBagConstraints();

        // Mengatur posisi logo di sebelah kanan tulisan.
        gbcLogo.gridx = 1;
        gbcLogo.gridy = 0;

        // Memberikan bagian ruang untuk logo.
        gbcLogo.weightx = 0.35;
        gbcLogo.weighty = 1.0;

        // Menempatkan logo di tengah ruang yang tersedia.
        gbcLogo.anchor = java.awt.GridBagConstraints.CENTER;

        // Memberikan jarak dari tepi panel.
        gbcLogo.insets = new java.awt.Insets(20, 10, 20, 25);

        // Menambahkan logo ke Dashboard.
        add(lblLogo, gbcLogo);

        // Memperbarui tampilan setelah layout diganti.
        revalidate();
        repaint();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        labelWelcome1 = new javax.swing.JLabel();
        labelSubtitle = new javax.swing.JLabel();
        labelSubtitle1 = new javax.swing.JLabel();
        lblLogo = new javax.swing.JLabel();
        btnDonasi = new javax.swing.JButton();

        setBackground(new java.awt.Color(234, 243, 220));
        setMaximumSize(new java.awt.Dimension(2147483647, 2147483647));
        setPreferredSize(new java.awt.Dimension(530, 380));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        labelWelcome1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        labelWelcome1.setForeground(new java.awt.Color(36, 107, 69));
        labelWelcome1.setText("Welcome, Pemilik Resto!");
        add(labelWelcome1, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 21, -1, -1));

        labelSubtitle.setForeground(new java.awt.Color(36, 107, 69));
        labelSubtitle.setText("Mau berbagi apa nih hari iniw??");
        labelSubtitle.setAlignmentY(0.0F);
        add(labelSubtitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 77, -1, 22));

        labelSubtitle1.setForeground(new java.awt.Color(36, 107, 69));
        labelSubtitle1.setText("LETS GOO donasin ;p");
        add(labelSubtitle1, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 105, -1, -1));

        lblLogo.setPreferredSize(new java.awt.Dimension(280, 260));
        add(lblLogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(247, 77, 132, 156));

        btnDonasi.setBackground(new java.awt.Color(242, 140, 40));
        btnDonasi.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDonasi.setForeground(new java.awt.Color(255, 255, 255));
        btnDonasi.setText("Mulai Donasi");
        btnDonasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDonasiActionPerformed(evt);
            }
        });
        add(btnDonasi, new org.netbeans.lib.awtextra.AbsoluteConstraints(51, 210, 127, -1));
    }// </editor-fold>//GEN-END:initComponents

    private void btnDonasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDonasiActionPerformed
        parent.pindahKe(2);
    }//GEN-LAST:event_btnDonasiActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDonasi;
    private javax.swing.JLabel labelSubtitle;
    private javax.swing.JLabel labelSubtitle1;
    private javax.swing.JLabel labelWelcome1;
    private javax.swing.JLabel lblLogo;
    // End of variables declaration//GEN-END:variables
}
