package com.mathkids.app.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class MainTeacherFrame extends JFrame {

    // Palette Warna Hijau GameMath
    private final Color HIJAU_UTAMA = new Color(46, 125, 50);      // Dark Emerald Green
    private final Color HIJAU_MUDA  = new Color(232, 245, 233);    // Soft Mint Green Background
    private final Color HIJAU_TEKS  = new Color(27, 94, 32);       // Dark Green Text
    private final Color HIJAU_CARD  = new Color(200, 230, 201);    // Accent Mint Card
    private final Color HIJAU_HOVER = new Color(165, 214, 167);    // Light Green Hover

    public MainTeacherFrame() {
        initComponents();
    }

    private void initComponents() {
        setTitle("GameMath - Dashboard Utama Guru (Offline Mode)");
        setSize(850, 550);
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Dibuat fullscreen agar konsisten
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 1. Header Panel
        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.setBackground(HIJAU_UTAMA);
        panelHeader.setBorder(new EmptyBorder(20, 30, 20, 30));

        // Judul Header
        JLabel lblTitle = new JLabel("Dashboard Guru GameMath");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitle.setForeground(Color.WHITE);

        JLabel lblSubtitle = new JLabel("Mode Pengelolaan Offline - Kelola Data Siswa & Bank Soal");
        lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitle.setForeground(new Color(200, 240, 200));

        JPanel panelTitleText = new JPanel(new GridLayout(2, 1, 0, 5));
        panelTitleText.setOpaque(false);
        panelTitleText.add(lblTitle);
        panelTitleText.add(lblSubtitle);

        // Tombol Logout
        JButton btnLogout = new JButton("Keluar");
        btnLogout.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnLogout.setBackground(new Color(211, 47, 47)); 
        btnLogout.setForeground(Color.BLACK); 
        btnLogout.setFocusPainted(false);
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin keluar?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                this.dispose();
                // new LoginForm().setVisible(true);
            }
        });

        panelHeader.add(panelTitleText, BorderLayout.WEST);
        panelHeader.add(btnLogout, BorderLayout.EAST);

        // 2. Main Body Panel (Grid 2x2)
        JPanel panelMain = new JPanel(new BorderLayout());
        panelMain.setBackground(HIJAU_MUDA);
        panelMain.setBorder(new EmptyBorder(30, 40, 30, 40));

        JPanel panelGrid = new JPanel(new GridLayout(2, 2, 25, 25));
        panelGrid.setOpaque(false);

        // Menambahkan 4 Kartu Menu Utama
        panelGrid.add(createDashboardCard("📝", "Bank Soal", "Kelola materi dan soal matematika"));
        panelGrid.add(createDashboardCard("👥", "Data Siswa", "Manajemen data dan akun peserta didik"));
        panelGrid.add(createDashboardCard("📊", "Rekap Nilai", "Pantau skor dan riwayat pengerjaan siswa"));
        panelGrid.add(createDashboardCard("🎮", "Simulasi Game", "Uji coba tampilan game secara langsung"));

        panelMain.add(panelGrid, BorderLayout.CENTER);

        // Memasukkan ke Frame Utama
        add(panelHeader, BorderLayout.NORTH);
        add(panelMain, BorderLayout.CENTER);
    }

    // Fungsi Khusus untuk Membuat Kartu Menu (Rapi & Tengah)
    private JButton createDashboardCard(String emoji, String title, String description) {
        JButton btn = new JButton();
        btn.setLayout(new GridBagLayout()); 
        btn.setBackground(HIJAU_CARD);
        btn.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(HIJAU_UTAMA, 2, true),
            new EmptyBorder(15, 15, 15, 15)
        ));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;

        // 1. Label Emoji (DIKEMBALIKAN KE VERSI ASLIMU AGAR NYALA/MUNCUL)
        JLabel lblIcon = new JLabel(emoji);
        lblIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 45)); 
        lblIcon.setForeground(HIJAU_TEKS);
        btn.add(lblIcon, gbc);

        // 2. Label Judul Menu
        gbc.gridy = 1;
        gbc.insets = new Insets(10, 0, 5, 0); 
        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setForeground(HIJAU_TEKS);
        btn.add(lblTitle, gbc);

        // 3. Label Deskripsi
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 0, 0);
        JLabel lblDesc = new JLabel("<html><div style='text-align: center; color: #2D5A2D;'>" + description + "</div></html>");
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.add(lblDesc, gbc);

        // Efek Hover
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(HIJAU_HOVER);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(HIJAU_CARD);
            }
        });

        // Event Klik Berdasarkan Judul Menu 
        btn.addActionListener(e -> {
            if (title.equals("Bank Soal")) {
                new BankSoalForm().setVisible(true);
            } else if (title.equals("Data Siswa")) {
                new DataSiswaForm().setVisible(true);
            } else if (title.equals("Rekap Nilai")) {
                new RekapNilaiForm().setVisible(true); 
            } else if (title.equals("Simulasi Game")) {
                new MenuGameForm().setVisible(true); 
            } else {
                JOptionPane.showMessageDialog(this, "Fitur " + title + " akan segera dibuka!", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        return btn;
    }
}