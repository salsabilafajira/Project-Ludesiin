/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import java.awt.*;
import java.sql.*;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import project.ludesiin.database.DatabaseConnection;
import project.ludesiin.model.User;
import project.ludesiin.service.DonationStructureService;

public class C_DashboardPemilik extends JPanel {

    private static final Color HIJAU = new Color(23, 99, 61);
    private static final Color KREM = new Color(253, 249, 241);
    private static final Color HIJAU_MUDA = new Color(234, 243, 220);
    private static final Color ORANYE = new Color(255, 153, 51);

    private final C_PemilikResto induk;
    private final User pengguna;

    private JLabel lblSapaan;
    private JLabel lblTotalDonasi;
    private JLabel lblTotalPorsi;
    private JLabel lblBulanIni;
    private DefaultTableModel modelTerbaru;
    private JTable tabelTerbaru;

    public C_DashboardPemilik(C_PemilikResto induk, User pengguna) {
        this.induk = induk;
        this.pengguna = pengguna;
        susunTampilan();
        muatData();
        addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentShown(java.awt.event.ComponentEvent e) {
                muatData();
            }
        });
    }

    private void susunTampilan() {
        setBackground(new Color(220, 228, 191));
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        setLayout(new BorderLayout());

        JPanel kartu = new JPanel(new BorderLayout(0, 16));
        kartu.setBackground(HIJAU_MUDA);
        kartu.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(kartu, BorderLayout.CENTER);

        // ===== Header: sapaan + tombol =====
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel teks = new JPanel(new GridLayout(2, 1, 0, 4));
        teks.setOpaque(false);
        lblSapaan = new JLabel("Halo, Pemilik Resto!");
        lblSapaan.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblSapaan.setForeground(HIJAU);
        JLabel sub = new JLabel("Mau berbagi apa nih hari ini? LETS GOO donasin ;p");
        sub.setForeground(HIJAU);
        teks.add(lblSapaan);
        teks.add(sub);

        JButton btnDonasi = new JButton("Mulai Donasi");
        btnDonasi.setBackground(ORANYE);
        btnDonasi.setForeground(Color.WHITE);
        btnDonasi.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnDonasi.setFocusPainted(false);
        btnDonasi.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnDonasi.addActionListener(e -> {
            if (induk != null) {
                induk.pindahKe(2); // 2 = Input Barang
            }
        });
        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.setBackground(HIJAU);
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnRefresh.setFocusPainted(false);
        btnRefresh.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnRefresh.addActionListener(e -> muatData());

        JPanel sisiKanan = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        sisiKanan.setOpaque(false);
        sisiKanan.add(btnRefresh);
        sisiKanan.add(btnDonasi);

        header.add(teks, BorderLayout.CENTER);
        header.add(sisiKanan, BorderLayout.EAST);

        // ===== Tiga kartu statistik =====
        lblTotalDonasi = new JLabel("0");
        lblTotalPorsi = new JLabel("0");
        lblBulanIni = new JLabel("0");

        JPanel baris = new JPanel(new GridLayout(1, 3, 12, 0));
        baris.setOpaque(false);
        baris.add(buatKartuStat("Total Donasi", lblTotalDonasi));
        baris.add(buatKartuStat("Total Porsi", lblTotalPorsi));
        baris.add(buatKartuStat("Donasi Bulan Ini", lblBulanIni));

        JPanel atas = new JPanel(new BorderLayout(0, 16));
        atas.setOpaque(false);
        atas.add(header, BorderLayout.NORTH);
        atas.add(baris, BorderLayout.CENTER);
        kartu.add(atas, BorderLayout.NORTH);

        // ===== Donasi terbaru =====
        JLabel judulTabel = new JLabel("Donasi Terbaru");
        judulTabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        judulTabel.setForeground(HIJAU);

        modelTerbaru = new DefaultTableModel(
                new Object[]{"Tanggal", "Nama Makanan", "Qty", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        tabelTerbaru = new JTable(modelTerbaru) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getRowCount() == 0) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                            RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    g2.setColor(HIJAU);
                    g2.setFont(new Font("SansSerif", Font.ITALIC, 14));
                    String t = "Belum ada donasi";
                    int x = (getWidth() - g2.getFontMetrics().stringWidth(t)) / 2;
                    g2.drawString(t, x, getParent().getHeight() / 2);
                    g2.dispose();
                }
            }
        };
        tabelTerbaru.setBackground(KREM);
        tabelTerbaru.setForeground(HIJAU);
        tabelTerbaru.setRowHeight(28);
        tabelTerbaru.setFillsViewportHeight(true);
        tabelTerbaru.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane sp = new JScrollPane(tabelTerbaru);
        sp.getViewport().setBackground(KREM);
        sp.setBorder(BorderFactory.createLineBorder(new Color(200, 210, 180)));

        JPanel bawah = new JPanel(new BorderLayout(0, 8));
        bawah.setOpaque(false);
        bawah.add(judulTabel, BorderLayout.NORTH);
        bawah.add(sp, BorderLayout.CENTER);
        kartu.add(bawah, BorderLayout.CENTER);
    }

    private JPanel buatKartuStat(String judul, JLabel angka) {
        JPanel p = new JPanel(new GridLayout(2, 1));
        p.setBackground(KREM);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 210, 180)),
                BorderFactory.createEmptyBorder(12, 16, 12, 16)));
        angka.setFont(new Font("SansSerif", Font.BOLD, 28));
        angka.setForeground(HIJAU);
        JLabel lbl = new JLabel(judul);
        lbl.setForeground(new Color(90, 120, 100));
        p.add(angka);
        p.add(lbl);
        return p;
    }

    // Dipanggil saat constructor dan setiap menu Dashboard dibuka.
    public void muatData() {
        if (pengguna == null) {
            return;
        }
        lblSapaan.setText("Halo, " + pengguna.getName() + "!");
        modelTerbaru.setRowCount(0);

        DonationStructureService struktur = DonationStructureService.getInstance();

        int totalDonasi = 0;
        int totalPorsi = 0;
        int bulanIni = 0;
        java.time.LocalDateTime awalBulan
                = LocalDate.now().withDayOfMonth(1).atStartOfDay();
        String awalBulanTeks = awalBulan.toLocalDate().toString();

        java.util.List<project.ludesiin.model.Donation> milikku = new java.util.ArrayList<>();
        for (project.ludesiin.model.Donation d : struktur.getLinkedList().keList()) {
            if (d.getOwnerId() == pengguna.getId()) {
                milikku.add(d);
                totalDonasi++;
                totalPorsi += d.getQuantity();
                // createdAt berformat yyyy-MM-dd HH:mm, bisa dibandingkan sebagai teks.
                if (d.getCreatedAt() != null && d.getCreatedAt().compareTo(awalBulanTeks) >= 0) {
                    bulanIni++;
                }
            }
        }

        lblTotalDonasi.setText(String.valueOf(totalDonasi));
        lblTotalPorsi.setText(String.valueOf(totalPorsi));
        lblBulanIni.setText(String.valueOf(bulanIni));

        // 5 donasi terbaru (Linked List urut lama ke baru, jadi dibalik).
        java.util.Collections.reverse(milikku);
        for (int i = 0; i < Math.min(5, milikku.size()); i++) {
            project.ludesiin.model.Donation d = milikku.get(i);
            modelTerbaru.addRow(new Object[]{
                d.getCreatedAt(), d.getFoodName(), d.getQuantity(), d.getStatus()
            });
        }
    }
}
