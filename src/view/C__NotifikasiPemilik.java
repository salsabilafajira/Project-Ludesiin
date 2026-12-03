/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;
// Menghubungkan halaman notifikasi dengan RequestDAO.

import project.ludesiin.dao.RequestDAO;

// Menggunakan model Request untuk menampung data permintaan.
import project.ludesiin.model.Request;

// Menggunakan List untuk menyimpan kumpulan permintaan.
import java.util.List;

// Menggunakan JOptionPane untuk menampilkan pesan kepada pengguna.
import javax.swing.JOptionPane;

/**
 *
 * @author Lenovo Thinkpad
 */
public class C__NotifikasiPemilik extends javax.swing.JPanel {
    // ======================================================
    // ATRIBUT UNTUK MENGELOLA DATA REQUEST
    // ======================================================

    // Objek DAO bertugas mengambil dan mengubah data request
    // yang tersimpan di database MySQL.
    private RequestDAO requestDAO = new RequestDAO();

    // Menyimpan ID akun pemilik yang sedang login.
    // Nilainya akan diberikan dari halaman sebelumnya.
    private int ownerId;

    // Menampung daftar permintaan makanan milik owner.
    private List<Request> daftarRequest;

    // Menyimpan request yang sedang ditampilkan pada kartu.
    private Request requestTerpilih;

    /**
     * Creates new form PanelNotifikasi
     */
    public C__NotifikasiPemilik() {
        initComponents();
        aturLayout();
    }

    // Constructor ini digunakan ketika halaman notifikasi
// dibuka oleh owner yang sudah berhasil login.
//
// Parameter ownerId berisi ID pengguna yang sedang login.
    public C__NotifikasiPemilik(int ownerId) {

        // Menginisialisasi seluruh komponen GUI.
        initComponents();
        aturLayout();

        // Menyimpan ID owner ke atribut class.
        this.ownerId = ownerId;

        // Mengambil data permintaan dari database.
        muatDataRequest(ownerId);
    }

    // ==========================================================
// METHOD MEMUAT DATA REQUEST
// ==========================================================
// Method ini mengambil data permintaan dari database
// berdasarkan ID owner yang sedang login.
//
// Parameter:
// ownerId = ID akun pemilik donasi.
//
// Method ini tidak mengembalikan nilai (void).
    public void muatDataRequest(int ownerId) {

        // Memanggil DAO untuk mengambil seluruh permintaan
        // yang berkaitan dengan donasi milik owner tersebut.
        daftarRequest = requestDAO.getRequestsByOwner(ownerId);

        // Memeriksa apakah database mengembalikan data.
        if (daftarRequest == null || daftarRequest.isEmpty()) {

            // Mengosongkan kartu apabila belum ada permintaan.
            requestTerpilih = null;

            jLabel1.setText("Belum ada penerima");
            labelSubtitle1.setText("Belum ada permintaan masuk");
            jLabel2.setText("-");
            jLabel10.setText("-");
            jLabel11.setText("-");
            jLabel12.setText("-");
            jLabel13.setText("-");

            // Menghentikan method karena tidak ada data
            // yang dapat ditampilkan.
            return;
        }

        // Mengambil permintaan pertama dari daftar.
        // Index 0 berarti data pertama dalam List.
        requestTerpilih = daftarRequest.get(0);

        // Menampilkan nama recipient.
        jLabel1.setText(requestTerpilih.getRecipientName());

        // Menampilkan waktu permintaan dibuat.
        labelSubtitle1.setText(
                "Penerima | " + requestTerpilih.getCreatedAt()
        );

        // Menampilkan status permintaan.
        jLabel2.setText(requestTerpilih.getStatus());

        // Menampilkan nama makanan yang diminta.
        jLabel10.setText(requestTerpilih.getFoodName());

        // Menampilkan jumlah makanan yang diminta.
        jLabel11.setText(
                requestTerpilih.getQuantity() + " porsi"
        );

        // Database saat ini belum memiliki kolom jam pengambilan
        // dan catatan, sehingga belum bisa menampilkan data tersebut.
        jLabel12.setText("Belum tersedia");
        jLabel13.setText("Belum tersedia");
    }

    // Menyusun ulang layout agar semua bagian memenuhi area konten
    private void aturLayout() {
        // Panel luar: latar sama seperti halaman lain, kartu penuh
        setBackground(new java.awt.Color(220, 228, 191));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));
        removeAll();
        setLayout(new java.awt.BorderLayout());
        add(jPanel1, java.awt.BorderLayout.CENTER);

        // jPanel1: judul di atas, panel hijau tua di tengah
        jPanel1.removeAll();
        jPanel1.setPreferredSize(null);
        jPanel1.setLayout(new java.awt.BorderLayout(0, 10));
        jPanel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));

        javax.swing.JPanel header = new javax.swing.JPanel(new java.awt.GridLayout(0, 1, 0, 4));
        header.setOpaque(false);
        header.add(labelWelcome1);
        header.add(labelSubtitle);
        jPanel1.add(header, java.awt.BorderLayout.NORTH);
        jPanel1.add(jPanel3, java.awt.BorderLayout.CENTER);

        // jPanel3: tombol filter di atas, daftar permintaan memenuhi sisanya
        jPanel3.removeAll();
        jPanel3.setLayout(new java.awt.BorderLayout(0, 10));
        jPanel3.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));

        javax.swing.JPanel filter = new javax.swing.JPanel(
                new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 0));
        filter.setOpaque(false);
        filter.add(jButton1);
        filter.add(jButton2);
        filter.add(jButton3);
        jPanel3.add(filter, java.awt.BorderLayout.NORTH);

        // Scroll hanya vertikal, tanpa scrollbar horizontal
        jScrollPane1.setPreferredSize(null);
        jScrollPane1.setBorder(null);
        jScrollPane1.setHorizontalScrollBarPolicy(
                javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.getVerticalScrollBar().setUnitIncrement(16);
        jPanel3.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        // jPanel4 (isi scroll): kartu request melebar penuh, menempel di atas
        jPanel4.removeAll();
        jPanel4.setLayout(new java.awt.BorderLayout());
        jPanel4.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel4.add(jPanel2, java.awt.BorderLayout.NORTH);

        // Teks "Lihat bukti" tadinya putih di atas abu-abu muda, jadi tidak terbaca
        btnChooseFile.setForeground(new java.awt.Color(36, 107, 69));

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

        jPanel1 = new javax.swing.JPanel();
        labelWelcome1 = new javax.swing.JLabel();
        labelSubtitle = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel4 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        labelSubtitle1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        btnChooseFile = new javax.swing.JButton();

        jPanel1.setBackground(new java.awt.Color(234, 243, 220));
        jPanel1.setPreferredSize(new java.awt.Dimension(530, 380));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        labelWelcome1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        labelWelcome1.setForeground(new java.awt.Color(36, 107, 69));
        labelWelcome1.setText("Ting!! ada pesan masukk nih ");
        jPanel1.add(labelWelcome1, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 21, -1, -1));

        labelSubtitle.setForeground(new java.awt.Color(153, 153, 153));
        labelSubtitle.setText("Permintaan pengambilan dari penerima");
        labelSubtitle.setAlignmentY(0.0F);
        jPanel1.add(labelSubtitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 50, -1, -1));

        jPanel3.setBackground(new java.awt.Color(36, 107, 69));

        jButton1.setBackground(new java.awt.Color(242, 140, 40));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Semua");

        jButton2.setBackground(new java.awt.Color(242, 140, 40));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Menunggu");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(242, 140, 40));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Dikonfirmasi");

        jScrollPane1.setBackground(new java.awt.Color(253, 249, 241));

        jPanel4.setBackground(new java.awt.Color(253, 249, 241));

        jPanel2.setBackground(new java.awt.Color(234, 243, 220));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(36, 107, 69));
        jLabel1.setText("Nama penerima ");

        labelSubtitle1.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        labelSubtitle1.setForeground(new java.awt.Color(153, 153, 153));
        labelSubtitle1.setText("Penerima · Hari ini, 10.30");
        labelSubtitle1.setAlignmentY(0.0F);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 0, 0));
        jLabel2.setText("Menunggu");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(36, 107, 69));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("-----------------------------------------------------------------------------");
        jLabel3.setAlignmentY(0.0F);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(36, 107, 69));
        jLabel4.setText("Detail");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(36, 107, 69));
        jLabel5.setText("Informasi");

        jLabel6.setForeground(new java.awt.Color(36, 107, 69));
        jLabel6.setText("Barang");

        jLabel7.setForeground(new java.awt.Color(36, 107, 69));
        jLabel7.setText("Jumlah");

        jLabel8.setForeground(new java.awt.Color(36, 107, 69));
        jLabel8.setText("Catatan");

        jLabel9.setForeground(new java.awt.Color(36, 107, 69));
        jLabel9.setText("Jam ambil");

        jLabel10.setForeground(new java.awt.Color(36, 107, 69));
        jLabel10.setText("Nasi kotak");

        jLabel11.setForeground(new java.awt.Color(36, 107, 69));
        jLabel11.setText("3 porsi");

        jLabel12.setForeground(new java.awt.Color(36, 107, 69));
        jLabel12.setText("13.00 WIB");

        jLabel13.setForeground(new java.awt.Color(36, 107, 69));
        jLabel13.setText("Diambil langsung");

        jButton4.setBackground(new java.awt.Color(242, 140, 40));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 10)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Dikonfirmasi");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        btnChooseFile.setBackground(new java.awt.Color(204, 204, 204));
        btnChooseFile.setFont(new java.awt.Font("Segoe UI", 1, 10)); // NOI18N
        btnChooseFile.setForeground(new java.awt.Color(255, 255, 255));
        btnChooseFile.setText("Lihat bukti");
        btnChooseFile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChooseFileActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabel4)
                                    .addGap(136, 136, 136))
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabel6)
                                    .addGap(132, 132, 132)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addGap(132, 132, 132))
                            .addComponent(jLabel9)
                            .addComponent(jLabel8))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel13)
                            .addComponent(jLabel12)
                            .addComponent(jLabel11)
                            .addComponent(jLabel10)
                            .addComponent(jLabel5))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(labelSubtitle1, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel1))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel2)))
                        .addGap(15, 15, 15))))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnChooseFile, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(labelSubtitle1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(15, 15, 15)))
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jLabel11))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(jLabel12))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jLabel13))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 16, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnChooseFile, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(59, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(88, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(jPanel4);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 398, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2)
                    .addComponent(jButton3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 338, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, -1, 380));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 440, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 473, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 6, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void btnChooseFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChooseFileActionPerformed
//        // Membuat jendela untuk memilih file dari komputer
//        JFileChooser chooser = new JFileChooser();
//
//        // Membuat filter agar hanya file gambar yang bisa dipilih
//        chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
//            "File Gambar", "jpg", "jpeg", "png"
//        ));
//
//        // Menampilkan jendela pemilihan file
//        int hasil = chooser.showOpenDialog(this);
//
//        // Mengecek apakah pengguna berhasil memilih gambar
//        if (hasil == JFileChooser.APPROVE_OPTION) {
//
//            // Mengambil lokasi file gambar yang dipilih
//            File file = chooser.getSelectedFile();
//
//            // Membaca gambar dari lokasi file
//            ImageIcon icon = new ImageIcon(file.getAbsolutePath());
//
//            // Mengatur ukuran gambar agar sesuai dengan JLabel
//            //            Image img = icon.getImage().getScaledInstance(
//                //                    lblFoto.getWidth(),
//                //                    lblFoto.getHeight(),
//                //                    Image.SCALE_SMOOTH
//                //            );
//            //
//            //            // Menampilkan gambar pada JLabel
//            //            lblFoto.setIcon(new ImageIcon(img));
//
//        }
    }//GEN-LAST:event_btnChooseFileActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnChooseFile;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel labelSubtitle;
    private javax.swing.JLabel labelSubtitle1;
    private javax.swing.JLabel labelWelcome1;
    // End of variables declaration//GEN-END:variables
}
