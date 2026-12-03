
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Color;
import javax.swing.JPanel;
import javax.swing.BorderFactory;
import javax.swing.Box;

public class D__PesananPenerima extends javax.swing.JPanel {

    // Constructor halaman Pesanan Penerima
    public D__PesananPenerima() {
        initComponents();

        // Mengatur ulang layout halaman Pesanan.
        setupResponsivePesanan();
    }

    // =====================================================
    // MENGATUR TAMPILAN HALAMAN PESANAN
    // =====================================================
    private void setupResponsivePesanan() {

        Color krem = new Color(253, 249, 241);
        Color hijauMuda = new Color(220, 228, 191);

        removeAll();
        setBackground(krem);
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // =================================================
        // 1. JUDUL
        // =================================================
        labelWelcome2.setFont(new java.awt.Font(
                "SansSerif", java.awt.Font.BOLD, 26));
        labelSubtitle.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.PLAIN, 16));

        labelWelcome2.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        labelSubtitle.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);

        JPanel bagianAtas = new JPanel();
        bagianAtas.setLayout(new javax.swing.BoxLayout(
                bagianAtas, javax.swing.BoxLayout.Y_AXIS));
        bagianAtas.setOpaque(false);
        bagianAtas.add(labelWelcome2);
        bagianAtas.add(Box.createVerticalStrut(6));
        bagianAtas.add(labelSubtitle);

        // =================================================
        // 2. KARTU MAKANAN
        // =================================================
        jPanel3.removeAll();
        jPanel3.setLayout(new BorderLayout(0, 12));
        jPanel3.setBackground(Color.WHITE);
        jPanel3.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        jPanel3.setPreferredSize(new Dimension(250, 320));

        // Foto makanan berada di tengah atas kartu.
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setPreferredSize(new Dimension(170, 140));

        JPanel fotoWrap = new JPanel(new java.awt.FlowLayout(
                java.awt.FlowLayout.CENTER, 0, 0));
        fotoWrap.setOpaque(false);
        fotoWrap.add(jLabel2);

        // Mengatur ukuran tulisan pada kartu makanan.
        labelWelcome1.setFont(new java.awt.Font(
                "SansSerif", java.awt.Font.BOLD, 18));
        labelSubtitle6.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.BOLD, 14));
        labelSubtitle2.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.PLAIN, 14));
        labelSubtitle4.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.PLAIN, 14));
        labelSubtitle5.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.PLAIN, 13));
        labelSubtitle7.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.PLAIN, 13));

        // Baris nama makanan dan jumlah porsi.
        JPanel barisNama = new JPanel(new BorderLayout());
        barisNama.setOpaque(false);
        barisNama.add(labelWelcome1, BorderLayout.WEST);
        barisNama.add(labelSubtitle6, BorderLayout.EAST);

        JPanel infoAtas = new JPanel(new java.awt.GridLayout(0, 1, 0, 6));
        infoAtas.setOpaque(false);
        infoAtas.add(barisNama);
        infoAtas.add(labelSubtitle2);
        infoAtas.add(labelSubtitle4);

        JPanel tengah = new JPanel(new BorderLayout());
        tengah.setOpaque(false);
        tengah.add(infoAtas, BorderLayout.NORTH);

        // Alamat dan nomor telepon di bagian bawah kartu.
        JPanel bawah = new JPanel(new BorderLayout());
        bawah.setOpaque(false);
        bawah.add(labelSubtitle5, BorderLayout.WEST);
        bawah.add(labelSubtitle7, BorderLayout.EAST);

        jPanel3.add(fotoWrap, BorderLayout.NORTH);
        jPanel3.add(tengah, BorderLayout.CENTER);
        jPanel3.add(bawah, BorderLayout.SOUTH);

        // Membungkus kartu agar berada di tengah.
        JPanel kartuWrap = new JPanel(new java.awt.GridBagLayout());
        kartuWrap.setOpaque(false);
        kartuWrap.add(jPanel3);

        // =================================================
        // 3. FORM BIODATA
        // =================================================
        JPanel panelForm = new JPanel(new java.awt.GridBagLayout());
        panelForm.setOpaque(false);
        panelForm.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 20));

        // Judul form.
        labelSubtitle8.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.BOLD, 18));

        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.insets = new java.awt.Insets(0, 0, 18, 0);
        panelForm.add(labelSubtitle8, gbc);

        // Menambahkan tiga baris isian biodata.
        tambahBaris(panelForm, labelSubtitle9, jTextField1, 1);
        tambahBaris(panelForm, labelSubtitle10, jTextField2, 2);
        tambahBaris(panelForm, labelSubtitle11, jTextField3, 3);

        // Mengatur ukuran tombol Keep.
        jButton2.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.BOLD, 16));
        jButton2.setPreferredSize(new Dimension(200, 46));

        java.awt.GridBagConstraints gbcTombol = new java.awt.GridBagConstraints();
        gbcTombol.gridx = 0;
        gbcTombol.gridy = 4;
        gbcTombol.gridwidth = 2;
        gbcTombol.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gbcTombol.insets = new java.awt.Insets(24, 0, 0, 0);
        panelForm.add(jButton2, gbcTombol);

        // =================================================
        // 4. MENGGABUNGKAN FORM DAN KARTU MAKANAN
        // =================================================
        jPanel4.removeAll();
        jPanel4.setLayout(new BorderLayout(25, 0));
        jPanel4.setBackground(hijauMuda);
        jPanel4.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        jPanel4.setPreferredSize(new Dimension(560, 380));

        jPanel4.add(panelForm, BorderLayout.CENTER);
        jPanel4.add(kartuWrap, BorderLayout.EAST);

        // =================================================
        // 5. SCROLL PANE
        // =================================================
        jPanel2.removeAll();
        jPanel2.setLayout(new BorderLayout());
        jPanel2.setBackground(krem);
        jPanel2.add(jPanel4, BorderLayout.CENTER);

        jScrollPane1.setViewportView(jPanel2);
        jScrollPane1.setHorizontalScrollBarPolicy(
                javax.swing.JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(
                javax.swing.JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        jScrollPane1.setBorder(BorderFactory.createEmptyBorder());
        jScrollPane1.getViewport().setBackground(krem);

        // =================================================
        // 6. MENYUSUN HALAMAN
        // =================================================
        jPanel1.removeAll();
        jPanel1.setLayout(new BorderLayout(0, 15));
        jPanel1.setBackground(krem);
        jPanel1.add(bagianAtas, BorderLayout.NORTH);
        jPanel1.add(jScrollPane1, BorderLayout.CENTER);

        add(jPanel1, BorderLayout.CENTER);

        // Memperbarui tampilan setelah layout diubah.
        revalidate();
        repaint();
    }

    // =====================================================
    // MENAMBAH SATU BARIS ISIAN PADA FORM
    // =====================================================
    private void tambahBaris(JPanel form, javax.swing.JLabel label,
            javax.swing.JTextField isian, int baris) {

        label.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.BOLD, 15));
        isian.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.PLAIN, 15));
        isian.setPreferredSize(new Dimension(200, 38));

        java.awt.GridBagConstraints g = new java.awt.GridBagConstraints();
        g.gridy = baris;

        // Kolom label di sebelah kiri.
        g.gridx = 0;
        g.anchor = java.awt.GridBagConstraints.WEST;
        g.insets = new java.awt.Insets(10, 0, 10, 20);
        form.add(label, g);

        // Kolom isian di sebelah kanan.
        g.gridx = 1;
        g.weightx = 1.0;
        g.fill = java.awt.GridBagConstraints.HORIZONTAL;
        g.insets = new java.awt.Insets(10, 0, 10, 0);
        form.add(isian, g);
    }

    // =====================================================
    // EVENT HANDLER
    // =====================================================
    // Method ini dipanggil ketika pengguna menekan Enter
    // pada kolom Jam Ambil.
    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {
        // Fungsi belum ditentukan.
    }

    // Method ini dipanggil ketika tombol Keep ditekan.
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        // Fungsi tombol Keep belum ditentukan.
    }

    /**
     * Method untuk menginisialisasi seluruh komponen Swing. Bagian ini dibuat
     * oleh NetBeans GUI Builder.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        labelSubtitle = new javax.swing.JLabel();
        labelWelcome2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        labelWelcome1 = new javax.swing.JLabel();
        labelSubtitle2 = new javax.swing.JLabel();
        labelSubtitle4 = new javax.swing.JLabel();
        labelSubtitle6 = new javax.swing.JLabel();
        labelSubtitle5 = new javax.swing.JLabel();
        labelSubtitle7 = new javax.swing.JLabel();
        labelSubtitle8 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        labelSubtitle9 = new javax.swing.JLabel();
        labelSubtitle10 = new javax.swing.JLabel();
        labelSubtitle11 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();

        jLabel1.setText("jLabel1");

        jPanel1.setBackground(new java.awt.Color(253, 249, 241));

        labelSubtitle.setForeground(new java.awt.Color(102, 102, 102));
        labelSubtitle.setText("selangkah lagi sebelum makanan tiba ditanganmu :p");
        labelSubtitle.setAlignmentY(0.0F);

        labelWelcome2.setFont(new java.awt.Font("SansSerif", 1, 18));
        labelWelcome2.setForeground(new java.awt.Color(23, 99, 61));
        labelWelcome2.setText("YEAYY, akhirnya makananmu udah fix!");

        jPanel2.setBackground(new java.awt.Color(253, 249, 241));
        jPanel4.setBackground(new java.awt.Color(220, 228, 191));
        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setBackground(new java.awt.Color(23, 99, 61));
        jLabel2.setForeground(new java.awt.Color(23, 99, 61));
        jLabel2.setText("Foto makanan");
        jLabel2.setBorder(javax.swing.BorderFactory.createLineBorder(
                new java.awt.Color(0, 0, 0)));

        labelWelcome1.setFont(new java.awt.Font("SansSerif", 1, 14));
        labelWelcome1.setForeground(new java.awt.Color(23, 99, 61));
        labelWelcome1.setText("Nasi kotak");

        labelSubtitle2.setFont(new java.awt.Font("Segoe UI", 0, 10));
        labelSubtitle2.setText("Padang Murah");
        labelSubtitle2.setAlignmentY(0.0F);

        labelSubtitle4.setFont(new java.awt.Font("Segoe UI", 0, 10));
        labelSubtitle4.setText("Makanan Berat");
        labelSubtitle4.setAlignmentY(0.0F);

        labelSubtitle6.setBackground(new java.awt.Color(220, 228, 191));
        labelSubtitle6.setFont(new java.awt.Font("Segoe UI", 1, 10));
        labelSubtitle6.setForeground(new java.awt.Color(23, 99, 61));
        labelSubtitle6.setText("10 porsi");
        labelSubtitle6.setAlignmentY(0.0F);

        labelSubtitle5.setFont(new java.awt.Font("Segoe UI", 0, 10));
        labelSubtitle5.setText("jl. mertojoyo");
        labelSubtitle5.setAlignmentY(0.0F);

        labelSubtitle7.setFont(new java.awt.Font("Segoe UI", 0, 10));
        labelSubtitle7.setText("085xxx");
        labelSubtitle7.setAlignmentY(0.0F);

        javax.swing.GroupLayout jPanel3Layout
                = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);

        jPanel3Layout.setHorizontalGroup(
                jPanel3Layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(15, 15, 15)
                                .addComponent(jLabel2,
                                        javax.swing.GroupLayout.PREFERRED_SIZE, 120,
                                        javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel3Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel3Layout.createParallelGroup(
                                        javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel3Layout.createSequentialGroup()
                                                .addComponent(labelWelcome1)
                                                .addPreferredGap(
                                                        javax.swing.LayoutStyle.ComponentPlacement.RELATED,
                                                        28, Short.MAX_VALUE)
                                                .addComponent(labelSubtitle6))
                                        .addGroup(jPanel3Layout.createSequentialGroup()
                                                .addComponent(labelSubtitle5,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE, 68,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(
                                                        javax.swing.LayoutStyle.ComponentPlacement.RELATED,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(labelSubtitle7,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE, 40,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel3Layout.createSequentialGroup()
                                                .addGroup(jPanel3Layout.createParallelGroup(
                                                        javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(labelSubtitle2,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE, 68,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(labelSubtitle4,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE, 68,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(0, 0, Short.MAX_VALUE)))
                                .addContainerGap())
        );

        jPanel3Layout.setVerticalGroup(
                jPanel3Layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(15, 15, 15)
                                .addComponent(jLabel2,
                                        javax.swing.GroupLayout.PREFERRED_SIZE, 92,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(
                                        javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(
                                        javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(labelWelcome1)
                                        .addComponent(labelSubtitle6))
                                .addPreferredGap(
                                        javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(labelSubtitle2)
                                .addPreferredGap(
                                        javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(labelSubtitle4)
                                .addPreferredGap(
                                        javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18,
                                        Short.MAX_VALUE)
                                .addGroup(jPanel3Layout.createParallelGroup(
                                        javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(labelSubtitle5)
                                        .addComponent(labelSubtitle7))
                                .addContainerGap())
        );

        labelSubtitle8.setFont(new java.awt.Font("Segoe UI", 1, 12));
        labelSubtitle8.setForeground(new java.awt.Color(242, 140, 40));
        labelSubtitle8.setText("ISI BIODATA");
        labelSubtitle8.setAlignmentY(0.0F);

        jTextField3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField3ActionPerformed(evt);
            }
        });

        labelSubtitle9.setForeground(new java.awt.Color(36, 107, 69));
        labelSubtitle9.setText("Nama ");

        labelSubtitle10.setForeground(new java.awt.Color(36, 107, 69));
        labelSubtitle10.setText("Qty");

        labelSubtitle11.setForeground(new java.awt.Color(36, 107, 69));
        labelSubtitle11.setText("Jam ambil");

        jButton2.setBackground(new java.awt.Color(242, 140, 40));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Keep");

        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout
                = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);

        jPanel4Layout.setHorizontalGroup(
                jPanel4Layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(
                                        javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addGap(15, 15, 15)
                                                .addGroup(jPanel4Layout.createParallelGroup(
                                                        javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(labelSubtitle9)
                                                        .addComponent(labelSubtitle10)
                                                        .addComponent(labelSubtitle11))
                                                .addPreferredGap(
                                                        javax.swing.LayoutStyle.ComponentPlacement.RELATED,
                                                        20, Short.MAX_VALUE)
                                                .addGroup(jPanel4Layout.createParallelGroup(
                                                        javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jTextField2,
                                                                javax.swing.GroupLayout.Alignment.TRAILING,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE, 102,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jTextField1,
                                                                javax.swing.GroupLayout.Alignment.TRAILING,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE, 102,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jTextField3,
                                                                javax.swing.GroupLayout.Alignment.TRAILING,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE, 102,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addContainerGap(
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addGroup(jPanel4Layout.createParallelGroup(
                                                        javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING,
                                                                jPanel4Layout.createSequentialGroup()
                                                                        .addComponent(labelSubtitle8,
                                                                                javax.swing.GroupLayout.PREFERRED_SIZE, 76,
                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addGap(57, 57, 57))
                                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING,
                                                                jPanel4Layout.createSequentialGroup()
                                                                        .addComponent(jButton2)
                                                                        .addGap(59, 59, 59)))))
                                .addPreferredGap(
                                        javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jPanel3,
                                        javax.swing.GroupLayout.PREFERRED_SIZE,
                                        javax.swing.GroupLayout.DEFAULT_SIZE,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(8, 8, 8))
        );

        jPanel4Layout.setVerticalGroup(
                jPanel4Layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(13, 13, 13)
                                .addGroup(jPanel4Layout.createParallelGroup(
                                        javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addComponent(jPanel3,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addContainerGap(
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addComponent(labelSubtitle8)
                                                .addGap(18, 18, 18)
                                                .addGroup(jPanel4Layout.createParallelGroup(
                                                        javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(jTextField1,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(labelSubtitle9))
                                                .addGap(18, 18, 18)
                                                .addGroup(jPanel4Layout.createParallelGroup(
                                                        javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(labelSubtitle10)
                                                        .addComponent(jTextField2,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(18, 18, 18)
                                                .addGroup(jPanel4Layout.createParallelGroup(
                                                        javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(labelSubtitle11)
                                                        .addComponent(jTextField3,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addPreferredGap(
                                                        javax.swing.LayoutStyle.ComponentPlacement.RELATED,
                                                        45, Short.MAX_VALUE)
                                                .addComponent(jButton2)
                                                .addGap(32, 32, 32))))
        );

        javax.swing.GroupLayout jPanel2Layout
                = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);

        jPanel2Layout.setHorizontalGroup(
                jPanel2Layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(15, 15, 15)
                                .addComponent(jPanel4,
                                        javax.swing.GroupLayout.DEFAULT_SIZE,
                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(20, 20, 20))
        );

        jPanel2Layout.setVerticalGroup(
                jPanel2Layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(15, 15, 15)
                                .addComponent(jPanel4,
                                        javax.swing.GroupLayout.PREFERRED_SIZE,
                                        javax.swing.GroupLayout.DEFAULT_SIZE,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(209, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(jPanel2);

        javax.swing.GroupLayout jPanel1Layout
                = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);

        jPanel1Layout.setHorizontalGroup(
                jPanel1Layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(
                                        javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addGap(14, 14, 14)
                                                .addGroup(jPanel1Layout.createParallelGroup(
                                                        javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jScrollPane1,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                                                .addGap(64, 64, 64)
                                                                .addComponent(labelSubtitle))))
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addGap(40, 40, 40)
                                                .addComponent(labelWelcome2)))
                                .addContainerGap(18, Short.MAX_VALUE))
        );

        jPanel1Layout.setVerticalGroup(
                jPanel1Layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING,
                                jPanel1Layout.createSequentialGroup()
                                        .addGap(20, 20, 20)
                                        .addComponent(labelWelcome2)
                                        .addPreferredGap(
                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(labelSubtitle)
                                        .addGap(18, 18, 18)
                                        .addComponent(jScrollPane1,
                                                javax.swing.GroupLayout.PREFERRED_SIZE, 322,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addContainerGap(19, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);

        layout.setHorizontalGroup(
                layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 400, Short.MAX_VALUE)
        );

        layout.setVerticalGroup(
                layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 300, Short.MAX_VALUE)
        );
    }
    // </editor-fold>

    // =====================================================
    // DEKLARASI VARIABEL KOMPONEN
    // =====================================================
    // Variables declaration - do not modify
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel labelSubtitle;
    private javax.swing.JLabel labelSubtitle2;
    private javax.swing.JLabel labelSubtitle4;
    private javax.swing.JLabel labelSubtitle5;
    private javax.swing.JLabel labelSubtitle6;
    private javax.swing.JLabel labelSubtitle7;
    private javax.swing.JLabel labelSubtitle8;
    private javax.swing.JLabel labelSubtitle9;
    private javax.swing.JLabel labelSubtitle10;
    private javax.swing.JLabel labelSubtitle11;
    private javax.swing.JLabel labelWelcome1;
    private javax.swing.JLabel labelWelcome2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    // End of variables declaration
}
