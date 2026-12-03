/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import project.ludesiin.model.User;
/**
 *
 * @author Lenovo Thinkpad
 */

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class C_PemilikResto extends javax.swing.JFrame {

    private C_DashboardPemilik panelDashboard;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(C_PemilikResto.class.getName());
    private CardLayout cardLayout;
    private int indexTerakhir = 0;
    // Menyimpan data pengguna yang sedang login.
// Data ini nantinya digunakan oleh halaman Input Barang dan Riwayat.
    private User pengguna;
    // Menyimpan panel riwayat agar bisa diperbarui setiap kali dibuka.
    private C__RiwayatPemilik panelRiwayat;
    private final String[] menu = {"Dashboard", "Edit Profil", "Input Barang", "Notifikasi", "Riwayat", "Logout"};
    private final String[] kartu = {"dashboard", "profil", "input", "notif", "riwayat"};

    /**
     * Creates new form DashboardPemilik
     */
// Constructor untuk membuka dashboard tanpa data pengguna.
    public C_PemilikResto() {
        this(null);
    }

// Constructor untuk membuka dashboard dengan data pengguna yang login.
    public C_PemilikResto(User pengguna) {
        // Memanggil komponen GUI yang dibuat oleh NetBeans.
        initComponents();

        // Menyimpan data pengguna ke atribut class.
        this.pengguna = pengguna;

        // Memeriksa apakah data pengguna tersedia.
        if (pengguna != null) {
            // Menampilkan nama pengguna pada bagian header.
            NamaResto.setText(pengguna.getName());
        }

        // Mengatur sistem perpindahan halaman.
        setupCardLayout();

// Mengatur menu navigasi dashboard.
        setupMenu();

// Membatasi tinggi area konten supaya window berhenti kira-kira
// sejajar dengan menu Logout dan tidak turun sampai menutupi taskbar.
        panelKonten.setPreferredSize(new java.awt.Dimension(843, 520));

// Menyesuaikan ukuran window setelah semua komponen terpasang.
        pack();

// Jaga-jaga: jangan sampai lebih tinggi dari area layar yang bisa dipakai.
        java.awt.Rectangle layar = java.awt.GraphicsEnvironment
                .getLocalGraphicsEnvironment().getMaximumWindowBounds();
        if (getHeight() > layar.height) {
            setSize(getWidth(), layar.height);
        }

// Menempatkan jendela di tengah layar.
        setLocationRelativeTo(null);
    }

    private void setupCardLayout() {
        cardLayout = new CardLayout();
        panelKonten.setLayout(cardLayout);

        panelDashboard = new C_DashboardPemilik(this, pengguna);
        panelKonten.add(panelDashboard, "dashboard");
// Menambahkan halaman Edit Profil Pemilik
        panelKonten.add(new C__EditProfilPemilik(this, pengguna), "profil");

// Menambahkan halaman Input Barang
        // Mengirim data pengguna yang sedang login ke halaman Input Barang.
        panelKonten.add(new C__InputBarangPemilik(pengguna), "input");

// Menambahkan halaman Notifikasi.
// Jika pengguna tersedia, ambil ID owner yang sedang login.
// ID tersebut dikirim ke halaman notifikasi agar data
// permintaan yang ditampilkan hanya milik owner tersebut.
        if (pengguna != null) {
            panelKonten.add(
                    new C__NotifikasiPemilik(pengguna.getId()),
                    "notif"
            );
        } else {
            // Kondisi ini hanya untuk dashboard yang dibuka tanpa login.
            panelKonten.add(
                    new C__NotifikasiPemilik(),
                    "notif"
            );
        }

// Membuat halaman riwayat dengan membawa data pengguna yang login.
        panelRiwayat = new C__RiwayatPemilik(pengguna);
        panelKonten.add(panelRiwayat, "riwayat");
    }

    // Dipanggil panel lain untuk pindah halaman (index sesuai urutan menu)
    public void pindahKe(int index) {
        listMenu.setSelectedIndex(index);
    }

    private void setupMenu() {
        listMenu.setModel(new AbstractListModel<String>() {
            public int getSize() {
                return menu.length;
            }

            public String getElementAt(int i) {
                return menu[i];
            }
        });
        listMenu.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listMenu.setSelectedIndex(0);
        listMenu.setFixedCellHeight(60);
        listMenu.setBackground(new Color(0x19, 0x66, 0x41));

        listMenu.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                JLabel lbl = (JLabel) super.getListCellRendererComponent(
                        list, value, index, isSelected, false);
                lbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
                lbl.setForeground(Color.WHITE);
                lbl.setBorder(new EmptyBorder(0, 12, 0, 0));
                lbl.setBackground(isSelected ? new Color(0x2E, 0x8B, 0x57)
                        : new Color(0x19, 0x66, 0x41));
                return lbl;
            }
        });

        listMenu.addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) {
                return;
            }
            int idx = listMenu.getSelectedIndex();
            if (idx == -1) {
                return;
            }

            if (idx == 5) {
                konfirmasiLogout();
            } else {
                indexTerakhir = idx;

                // Memperbarui tabel setiap kali pemilik membuka menu Riwayat.
                if (idx == 4 && panelRiwayat != null) {
                    panelRiwayat.muatRiwayat();
                }

                // Menampilkan halaman sesuai menu yang dipilih.
                cardLayout.show(panelKonten, kartu[idx]);
            }
        });
    }

    private void konfirmasiLogout() {
        int pilih = JOptionPane.showOptionDialog(this,
                "Yakin nih mau logout?", "Logout",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null,
                new String[]{"Yakin banget!", "Ngga dulu deh"}, "Ngga dulu deh");

        if (pilih == 0) {
            new A_LoginFrame().setVisible(true);
            this.dispose();
        } else {
            listMenu.setSelectedIndex(indexTerakhir);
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

        PanelMenu = new javax.swing.JPanel();
        judul = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        listMenu = new javax.swing.JList<>();
        panelHeader = new javax.swing.JPanel();
        NamaResto = new javax.swing.JLabel();
        panelKonten = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        PanelMenu.setBackground(new java.awt.Color(23, 99, 61));

        judul.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        judul.setForeground(new java.awt.Color(255, 248, 232));
        judul.setText("LUDESIIN!");

        jScrollPane1.setBackground(new java.awt.Color(23, 99, 61));
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        listMenu.setBackground(new java.awt.Color(23, 99, 61));
        listMenu.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        listMenu.setForeground(new java.awt.Color(255, 255, 255));
        listMenu.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Dashboard", "Edit Profil", "Input Barang", "Notifikasi", "Riwayat", "Logout", " " };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        listMenu.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_INTERVAL_SELECTION);
        listMenu.setFixedCellHeight(55);
        listMenu.setFixedCellWidth(180);
        listMenu.setSelectionBackground(new java.awt.Color(234, 243, 220));
        listMenu.setSelectionForeground(new java.awt.Color(23, 92, 59));
        listMenu.setVerifyInputWhenFocusTarget(false);
        listMenu.setVisibleRowCount(6);
        jScrollPane1.setViewportView(listMenu);

        panelHeader.setBackground(new java.awt.Color(253, 249, 241));

        NamaResto.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        NamaResto.setForeground(new java.awt.Color(23, 99, 61));
        NamaResto.setText("Nama Resto");

        javax.swing.GroupLayout panelHeaderLayout = new javax.swing.GroupLayout(panelHeader);
        panelHeader.setLayout(panelHeaderLayout);
        panelHeaderLayout.setHorizontalGroup(
            panelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelHeaderLayout.createSequentialGroup()
                .addContainerGap(437, Short.MAX_VALUE)
                .addComponent(NamaResto)
                .addGap(14, 14, 14))
        );
        panelHeaderLayout.setVerticalGroup(
            panelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelHeaderLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(NamaResto)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        panelKonten.setBackground(new java.awt.Color(220, 228, 191));
        panelKonten.setLayout(new java.awt.CardLayout());

        javax.swing.GroupLayout PanelMenuLayout = new javax.swing.GroupLayout(PanelMenu);
        PanelMenu.setLayout(PanelMenuLayout);
        PanelMenuLayout.setHorizontalGroup(
            PanelMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelMenuLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(PanelMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(judul))
                .addGap(18, 18, 18)
                .addGroup(PanelMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelKonten, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10))
        );
        PanelMenuLayout.setVerticalGroup(
            PanelMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelMenuLayout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(PanelMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(PanelMenuLayout.createSequentialGroup()
                        .addComponent(panelHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(panelKonten, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(PanelMenuLayout.createSequentialGroup()
                        .addComponent(judul)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(21, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(PanelMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(PanelMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
        java.awt.EventQueue.invokeLater(() -> new C_PemilikResto().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel NamaResto;
    private javax.swing.JPanel PanelMenu;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel judul;
    private javax.swing.JList<String> listMenu;
    private javax.swing.JPanel panelHeader;
    private javax.swing.JPanel panelKonten;
    // End of variables declaration//GEN-END:variables
}
