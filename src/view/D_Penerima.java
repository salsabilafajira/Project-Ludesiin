/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

/**
 *
 * @author Lenovo Thinkpad
 */
import java.awt.CardLayout;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Color;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JPanel;

public class D_Penerima extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(D_Penerima.class.getName());

    // Mengatur perpindahan halaman menggunakan CardLayout
    private CardLayout cardLayout;

    // Menyimpan indeks menu terakhir yang dipilih
    private int indexTerakhir = 0;

    // Daftar menu pada sidebar Penerima
    private final String[] menu = {
        "Dashboard",
        "Pesanan",
        "Riwayat",
        "Logout"
    };

    // Nama kartu untuk setiap halaman
    private final String[] kartu = {
        "dashboard",
        "pesanan",
        "riwayat"
    };
    
    // Menyimpan menu terakhir yang dipilih sebelum pengguna menekan Logout
    private int menuTerakhirDipilih = 0;
       /**
     * Creates new form D_Penerima
     */
    public D_Penerima() {
        initComponents();
        
        // Mengatur ukuran awal jendela aplikasi.
        setSize(1100, 680);

        // Membatasi ukuran minimum agar komponen tidak bertumpuk.
        setMinimumSize(new Dimension(900, 600));

        // Mengatur ulang layout utama agar responsif.
        setupResponsiveLayout();
        
        // Membuat posisi JFrame berada di tengah layar
        setLocationRelativeTo(null);

        // Memasukkan semua halaman ke dalam panelKonten
        setupCardLayout();

        // Mengatur menu sidebar agar bisa berpindah halaman
        setupMenu();    
    }
    
    // =====================================================
    // METHOD UNTUK MENGGABUNGKAN SEMUA HALAMAN PENERIMA
    // =====================================================
    private void setupCardLayout() {

        // Membuat pengatur halaman CardLayout
        cardLayout = new CardLayout();

        // Memasang CardLayout pada panelKonten
        panelKonten.setLayout(cardLayout);

        // Memasukkan halaman Dashboard
        panelKonten.add(new D__DashboardPenerima
        (), "dashboard");

        // Memasukkan halaman Pesanan
        panelKonten.add(new D__PesananPenerima(), "pesanan");

        // Memasukkan halaman Riwayat
        panelKonten.add(new D__RiwayatPenerima(), "riwayat");

        // Menampilkan Dashboard sebagai halaman pertama
        cardLayout.show(panelKonten, "dashboard");
    }
    
    // =====================================================
    // METHOD UNTUK MENGATUR MENU SIDEBAR
    // =====================================================
    private void setupMenu() {

        // Membuat model untuk daftar menu sidebar
        DefaultListModel<String> model = new DefaultListModel<>();

        // Memasukkan nama-nama menu
        model.addElement("Dashboard");
        model.addElement("Pesanan");
        model.addElement("Riwayat");
        model.addElement("Logout");

        // Memasang model ke list menu
        listMenu.setModel(model);

        // Menentukan nama kartu yang sesuai dengan menu
        String[] kartu = {"dashboard", "pesanan", "riwayat"};

        // Menjalankan perintah ketika pengguna memilih menu
        listMenu.addListSelectionListener(e -> {

            // Menghindari event yang berjalan berulang saat pilihan berubah
            if (e.getValueIsAdjusting()) {
                return;
            }

            // Mengambil nomor menu yang dipilih
            int index = listMenu.getSelectedIndex();

            // Memastikan ada menu yang dipilih
            if (index == -1) {
                return;
            }

            // Jika pengguna memilih Logout
            if (index == 3) {

                // Membuka popup konfirmasi logout
                C__Logout popup = new C__Logout(this, true);
                popup.setVisible(true);

                // Setelah popup ditutup, kembalikan pilihan ke menu sebelumnya
                listMenu.setSelectedIndex(menuTerakhirDipilih);

                return;
            }

            // Menyimpan pilihan menu terakhir yang valid
            menuTerakhirDipilih = index;

            // Menampilkan halaman sesuai menu yang dipilih
            cardLayout.show(panelKonten, kartu[index]);
        });
    }

    // =====================================================
    // MENGATUR LAYOUT UTAMA AGAR RESPONSIF
    // =====================================================
    private void setupResponsiveLayout() {
 
        Color hijau = new Color(23, 99, 61);
 
        // Panel utama berwarna hijau dengan jarak di sekeliling.
        PanelMenu.setBackground(hijau);
        PanelMenu.removeAll();
        PanelMenu.setLayout(new BorderLayout(25, 0));
        PanelMenu.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
 
        // =================================================
        // SIDEBAR: judul di atas (rata tengah), menu tepat di bawahnya
        // =================================================
        JPanel sidebar = new JPanel(new BorderLayout(0, 25));
        sidebar.setBackground(hijau);
        sidebar.setPreferredSize(new Dimension(230, 0));
 
        // Judul aplikasi: lebih besar dan berada di tengah sidebar.
        judul.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 32));
        judul.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        judul.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
 
        // Menu: tulisan lebih besar, baris lebih tinggi.
        listMenu.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 18));
        listMenu.setFixedCellHeight(60);
        listMenu.setFixedCellWidth(-1); // lebar mengikuti sidebar
 
        // Memberi jarak kiri pada tulisan menu agar tidak menempel di tepi.
        listMenu.setCellRenderer(new javax.swing.DefaultListCellRenderer() {
            @Override
            public java.awt.Component getListCellRendererComponent(
                    javax.swing.JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {
 
                javax.swing.JLabel label = (javax.swing.JLabel)
                        super.getListCellRendererComponent(
                                list, value, index, isSelected, false);
 
                label.setBorder(BorderFactory.createEmptyBorder(0, 24, 0, 10));
                return label;
            }
        });
 
        // Menu dipasang langsung (tanpa JScrollPane) dan menempel di atas.
        JPanel panelDaftarMenu = new JPanel(new BorderLayout());
        panelDaftarMenu.setBackground(hijau);
        panelDaftarMenu.add(listMenu, BorderLayout.NORTH);
 
        sidebar.add(judul, BorderLayout.NORTH);
        sidebar.add(panelDaftarMenu, BorderLayout.CENTER);
 
        // =================================================
        // BAGIAN KONTEN UTAMA
        // =================================================
        JPanel areaUtama = new JPanel(new BorderLayout(0, 20));
        areaUtama.setBackground(hijau);
 
        // Header: nama pengguna di kanan, tulisan lebih besar.
        panelHeader.removeAll();
        panelHeader.setLayout(new BorderLayout());
        panelHeader.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
 
        NamaKamu.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 17));
        panelHeader.add(NamaKamu, BorderLayout.EAST);
 
        // Area konten memenuhi sisa ruang.
        panelKonten.setLayout(new CardLayout());
        panelKonten.setBackground(new Color(253, 249, 241));
        panelKonten.setMinimumSize(new Dimension(0, 0));
 
        areaUtama.add(panelHeader, BorderLayout.NORTH);
        areaUtama.add(panelKonten, BorderLayout.CENTER);
 
        // Menyatukan sidebar dan konten.
        PanelMenu.add(sidebar, BorderLayout.WEST);
        PanelMenu.add(areaUtama, BorderLayout.CENTER);
 
        PanelMenu.revalidate();
        PanelMenu.repaint();
 
        // Mengatur layout JFrame.
        getContentPane().setLayout(new BorderLayout());
        getContentPane().removeAll();
        getContentPane().add(PanelMenu, BorderLayout.CENTER);
    }
    
    // =====================================================
    // METHOD PINDAH KE HALAMAN PESANAN PENERIMA
    // =====================================================
    public void tampilkanPesanan() {

        // Menampilkan halaman Pesanan melalui CardLayout
        cardLayout.show(panelKonten, "pesanan");

        // Mengubah pilihan menu menjadi Pesanan
        listMenu.setSelectedIndex(1);

        // Menyimpan posisi menu terakhir
        menuTerakhirDipilih = 1;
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
        NamaKamu = new javax.swing.JLabel();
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
            String[] strings = { "Dashboard", "Pesanan", "Riwayat", "Logout", " " };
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

        NamaKamu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        NamaKamu.setForeground(new java.awt.Color(23, 99, 61));
        NamaKamu.setText("Nama Kamu");

        javax.swing.GroupLayout panelHeaderLayout = new javax.swing.GroupLayout(panelHeader);
        panelHeader.setLayout(panelHeaderLayout);
        panelHeaderLayout.setHorizontalGroup(
            panelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelHeaderLayout.createSequentialGroup()
                .addContainerGap(437, Short.MAX_VALUE)
                .addComponent(NamaKamu)
                .addGap(14, 14, 14))
        );
        panelHeaderLayout.setVerticalGroup(
            panelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelHeaderLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(NamaKamu)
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
                .addGroup(PanelMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelKonten, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
        java.awt.EventQueue.invokeLater(() -> new D_Penerima().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel NamaKamu;
    private javax.swing.JPanel PanelMenu;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel judul;
    private javax.swing.JList<String> listMenu;
    private javax.swing.JPanel panelHeader;
    private javax.swing.JPanel panelKonten;
    // End of variables declaration//GEN-END:variables
}
