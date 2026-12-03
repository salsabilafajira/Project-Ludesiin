/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;
// Mengimpor AuthService untuk menjalankan proses registrasi.

import project.ludesiin.service.AuthService;

// Mengimpor User untuk menggunakan data pengguna jika diperlukan.
import project.ludesiin.model.User;

// Mengimpor JOptionPane untuk menampilkan pesan kepada pengguna.
import javax.swing.JOptionPane;

/**
 *
 * @author Lenovo Thinkpad
 */
public class B_RegisterFrame extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(B_RegisterFrame.class.getName());

    /**
     * Creates new form RegisterFrame
     */
    public B_RegisterFrame() {
        initComponents();

        // ======================================================
        // 1. MENGATUR GAMBAR
        // ======================================================
        // Mengecek apakah file gambar tersedia.
        java.io.File fileGambar = new java.io.File(
                "src/images/ilustrasi-donasi.png"
        );

        System.out.println("File tersedia: " + fileGambar.exists());
        System.out.println("Lokasi file: " + fileGambar.getAbsolutePath());

        // Mengambil lokasi gambar dari folder resources.
        java.net.URL lokasiGambar = getClass().getResource(
                "/images/ilustrasi-donasi.png"
        );

        System.out.println("Lokasi gambar: " + lokasiGambar);

        // Memeriksa apakah gambar berhasil ditemukan.
        if (lokasiGambar != null) {

            // Membaca gambar asli.
            java.awt.Image gambar = new javax.swing.ImageIcon(
                    lokasiGambar
            ).getImage();

            // Mengatur batas maksimal ukuran gambar.
            int lebarMaksimal = 195;
            int tinggiMaksimal = 165;

            // Mengambil ukuran asli gambar.
            int lebarAsli = gambar.getWidth(null);
            int tinggiAsli = gambar.getHeight(null);

            // Menghitung skala agar gambar tidak terpotong.
            double skala = Math.min(
                    (double) lebarMaksimal / lebarAsli,
                    (double) tinggiMaksimal / tinggiAsli
            );

            // Menghitung ukuran gambar setelah diperkecil.
            int lebarBaru = (int) (lebarAsli * skala);
            int tinggiBaru = (int) (tinggiAsli * skala);

            // Memperkecil gambar tanpa mengubah perbandingan ukurannya.
            java.awt.Image gambarKecil = gambar.getScaledInstance(
                    lebarBaru,
                    tinggiBaru,
                    java.awt.Image.SCALE_SMOOTH
            );

            // Memasang gambar pada JLabel.
            lblLogo.setIcon(new javax.swing.ImageIcon(gambarKecil));

            // Mengatur posisi gambar di tengah JLabel.
            lblLogo.setHorizontalAlignment(javax.swing.JLabel.CENTER);
            lblLogo.setVerticalAlignment(javax.swing.JLabel.CENTER);

        } else {
            System.out.println("Gambar tidak ditemukan!");
        }

        // ======================================================
        // 2. MENGATUR ROLE PENGGUNA
        // ======================================================
        // Menjadikan Pemilik Resto sebagai pilihan awal.
        rbPemilik.setSelected(true);
        panelBiodataResto.setVisible(true);

// Pemilik Resto dipilih -> tampilkan biodata resto
        rbPemilik.addActionListener(e -> aturTampilanRole(true));

// Penerima dipilih -> sembunyikan biodata resto
        rbPenerima.addActionListener(e -> aturTampilanRole(false));

        // Ketika Pemilik Resto dipilih, panel biodata akan muncul.
        rbPemilik.addActionListener(e -> {
            panelBiodataResto.setVisible(true);
            panelBiodataResto.getParent().revalidate();
            panelBiodataResto.getParent().repaint();
        });

        // Ketika Penerima dipilih, panel biodata akan disembunyikan.
        rbPenerima.addActionListener(e -> {
            panelBiodataResto.setVisible(false);
            panelBiodataResto.getParent().revalidate();
            panelBiodataResto.getParent().repaint();
        });

        // ======================================================
        // 3. MENGATUR PASSWORD
        // ======================================================
        // Menghapus teks bawaan dari komponen JPasswordField.
        Password.setText("");

        // ======================================================
        // 4. MENGHUBUNGKAN TOMBOL DAFTAR
        // ======================================================
        // Menjalankan method prosesRegistrasi()
        // ketika tombol DAFTAR ditekan.
        jButton1.addActionListener(e -> prosesRegistrasi());
        
        setLocationRelativeTo(null);
    }

    // Menampilkan/menyembunyikan biodata resto, lalu menyesuaikan ukuran window
    private void aturTampilanRole(boolean tampilkanBiodata) {
        panelBiodataResto.setVisible(tampilkanBiodata);

        // Menyesuaikan ukuran window dengan isi form
        pack();

        // Menjaga window tetap di tengah layar
        setLocationRelativeTo(null);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        pnlBrand = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        pnlForm = new javax.swing.JPanel();
        labelSubtitle = new javax.swing.JLabel();
        labelWelcome1 = new javax.swing.JLabel();
        NamaLengkap = new javax.swing.JTextField();
        Password = new javax.swing.JPasswordField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        rbPemilik = new javax.swing.JRadioButton();
        rbPenerima = new javax.swing.JRadioButton();
        panelBiodataResto = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        namaResto = new javax.swing.JTextField();
        Alamat = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        NoHp = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        Kategori = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        lblLogo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlBrand.setBackground(new java.awt.Color(220, 228, 191));

        jLabel4.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(53, 96, 63));
        jLabel4.setText("LUDESIIN!");

        jLabel5.setFont(new java.awt.Font("Arial", 2, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(53, 96, 63));
        jLabel5.setText("Stop buang makanan");

        jLabel6.setFont(new java.awt.Font("Arial", 2, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(53, 96, 63));
        jLabel6.setText("Start berbagi!");

        pnlForm.setBackground(new java.awt.Color(253, 249, 241));

        labelSubtitle.setForeground(new java.awt.Color(240, 149, 49));
        labelSubtitle.setText("daftarin diri kamu yuk!!");

        labelWelcome1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        labelWelcome1.setForeground(new java.awt.Color(36, 107, 69));
        labelWelcome1.setText("Create Account");

        NamaLengkap.setBackground(new java.awt.Color(253, 253, 253));
        NamaLengkap.setColumns(30);
        NamaLengkap.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        NamaLengkap.setForeground(new java.awt.Color(69, 69, 69));
        NamaLengkap.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NamaLengkapActionPerformed(evt);
            }
        });

        Password.setText("jPasswordField1");
        Password.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PasswordActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(53, 96, 63));
        jLabel1.setText("Password");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(53, 96, 63));
        jLabel2.setText("Nama Lengkap");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(53, 96, 63));
        jLabel7.setText("Daftar Sebagai");

        buttonGroup1.add(rbPemilik);
        rbPemilik.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        rbPemilik.setForeground(new java.awt.Color(240, 149, 49));
        rbPemilik.setText("Pemilik Resto");
        rbPemilik.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        buttonGroup1.add(rbPenerima);
        rbPenerima.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        rbPenerima.setForeground(new java.awt.Color(240, 149, 49));
        rbPenerima.setText("Penerima");
        rbPenerima.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        panelBiodataResto.setBackground(new java.awt.Color(234, 243, 220));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 8)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(53, 96, 63));
        jLabel3.setText("Nama Resto");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 8)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(53, 96, 63));
        jLabel8.setText("Alamat");

        namaResto.setFont(new java.awt.Font("Segoe UI", 0, 8)); // NOI18N

        Alamat.setFont(new java.awt.Font("Segoe UI", 0, 8)); // NOI18N

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 8)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(53, 96, 63));
        jLabel9.setText("No Hp");

        NoHp.setFont(new java.awt.Font("Segoe UI", 0, 8)); // NOI18N

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 8)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(53, 96, 63));
        jLabel10.setText("Kategori");

        Kategori.setFont(new java.awt.Font("Segoe UI", 0, 8)); // NOI18N
        Kategori.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Restoran", "Cafe", "Rumah Produksi", "Other" }));
        Kategori.setPreferredSize(new java.awt.Dimension(64, 22));

        javax.swing.GroupLayout panelBiodataRestoLayout = new javax.swing.GroupLayout(panelBiodataResto);
        panelBiodataResto.setLayout(panelBiodataRestoLayout);
        panelBiodataRestoLayout.setHorizontalGroup(
            panelBiodataRestoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBiodataRestoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBiodataRestoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(namaResto, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Alamat, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(NoHp, javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelBiodataRestoLayout.createSequentialGroup()
                        .addGroup(panelBiodataRestoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9)
                            .addComponent(jLabel10))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(Kategori, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        panelBiodataRestoLayout.setVerticalGroup(
            panelBiodataRestoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBiodataRestoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(namaResto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Alamat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(NoHp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Kategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jButton1.setBackground(new java.awt.Color(242, 140, 40));
        jButton1.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("DAFTAR");
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout pnlFormLayout = new javax.swing.GroupLayout(pnlForm);
        pnlForm.setLayout(pnlFormLayout);
        pnlFormLayout.setHorizontalGroup(
            pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormLayout.createSequentialGroup()
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlFormLayout.createSequentialGroup()
                        .addGap(75, 75, 75)
                        .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labelWelcome1)
                            .addGroup(pnlFormLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(labelSubtitle))))
                    .addGroup(pnlFormLayout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel7)
                            .addComponent(jLabel2)
                            .addComponent(jLabel1)
                            .addComponent(NamaLengkap, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(Password, javax.swing.GroupLayout.DEFAULT_SIZE, 242, Short.MAX_VALUE)
                            .addGroup(pnlFormLayout.createSequentialGroup()
                                .addComponent(rbPemilik)
                                .addGap(18, 18, 18)
                                .addComponent(rbPenerima))
                            .addComponent(panelBiodataResto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(pnlFormLayout.createSequentialGroup()
                        .addGap(49, 49, 49)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        pnlFormLayout.setVerticalGroup(
            pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labelWelcome1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelSubtitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(NamaLengkap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Password, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rbPemilik)
                    .addComponent(rbPenerima))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelBiodataResto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton1)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        lblLogo.setPreferredSize(new java.awt.Dimension(280, 260));

        javax.swing.GroupLayout pnlBrandLayout = new javax.swing.GroupLayout(pnlBrand);
        pnlBrand.setLayout(pnlBrandLayout);
        pnlBrandLayout.setHorizontalGroup(
            pnlBrandLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBrandLayout.createSequentialGroup()
                .addGroup(pnlBrandLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlBrandLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(pnlBrandLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel4))
                        .addGap(41, 41, 41))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlBrandLayout.createSequentialGroup()
                        .addContainerGap(28, Short.MAX_VALUE)
                        .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27))
                    .addGroup(pnlBrandLayout.createSequentialGroup()
                        .addGap(60, 60, 60)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(pnlForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );
        pnlBrandLayout.setVerticalGroup(
            pnlBrandLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBrandLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(pnlBrandLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlForm, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnlBrandLayout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jLabel4)
                        .addGap(36, 36, 36)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel6)
                        .addGap(37, 37, 37)
                        .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pnlBrand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pnlBrand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void PasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PasswordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PasswordActionPerformed

    private void NamaLengkapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NamaLengkapActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NamaLengkapActionPerformed

// ==========================================================
// METHOD PROSES REGISTRASI
// ==========================================================
// Method ini digunakan untuk mengambil data dari form
// kemudian mengirimkannya ke AuthService untuk disimpan
// ke dalam database.
    private void prosesRegistrasi() {

        // Mengambil nama lengkap dari JTextField.
        String name = NamaLengkap.getText().trim();

        // Mengambil password dari JPasswordField.
        String password = new String(Password.getPassword());

        // Variabel untuk menyimpan pilihan role pengguna.
        String role;

        // Memeriksa apakah pengguna memilih Pemilik Resto.
        if (rbPemilik.isSelected()) {

            role = "OWNER";

            // Memeriksa apakah pengguna memilih Penerima.
        } else if (rbPenerima.isSelected()) {

            role = "RECIPIENT";

        } else {

            // Jika belum memilih role, tampilkan pesan.
            JOptionPane.showMessageDialog(
                    this,
                    "Silakan pilih jenis akun terlebih dahulu!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // ======================================================
        // VALIDASI INPUT
        // ======================================================
        // Memeriksa apakah nama masih kosong.
        if (name.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Nama lengkap wajib diisi!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );

            NamaLengkap.requestFocus();
            return;
        }

        // Memeriksa apakah password masih kosong.
        if (password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Password wajib diisi!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );

            Password.requestFocus();
            return;
        }

        // ======================================================
        // PROSES REGISTRASI
        // ======================================================
        // Membuat objek AuthService untuk mengakses
        // method register() yang terhubung dengan database.
        AuthService authService = new AuthService();

        // Mengirim nama, password, dan role ke AuthService.
        boolean berhasil = authService.register(
                name,
                password,
                role
        );

        // ======================================================
        // HASIL REGISTRASI
        // ======================================================
        // Memeriksa apakah registrasi berhasil.
        if (berhasil) {

            // Menampilkan pesan bahwa akun berhasil dibuat.
            JOptionPane.showMessageDialog(
                    this,
                    "Registrasi berhasil!\nSilakan login menggunakan akun Anda.",
                    "Registrasi Berhasil",
                    JOptionPane.INFORMATION_MESSAGE
            );

            // Membuka halaman Login.
            new A_LoginFrame().setVisible(true);

            // Menutup halaman Register.
            this.dispose();

        } else {

            // Menampilkan pesan jika registrasi gagal.
            JOptionPane.showMessageDialog(
                    this,
                    "Registrasi gagal!\n"
                    + "Periksa kembali data atau pastikan nama belum digunakan.",
                    "Registrasi Gagal",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new B_RegisterFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField Alamat;
    private javax.swing.JComboBox<String> Kategori;
    private javax.swing.JTextField NamaLengkap;
    private javax.swing.JTextField NoHp;
    private javax.swing.JPasswordField Password;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel labelSubtitle;
    private javax.swing.JLabel labelWelcome1;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JTextField namaResto;
    private javax.swing.JPanel panelBiodataResto;
    private javax.swing.JPanel pnlBrand;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JRadioButton rbPemilik;
    private javax.swing.JRadioButton rbPenerima;
    // End of variables declaration//GEN-END:variables
}
