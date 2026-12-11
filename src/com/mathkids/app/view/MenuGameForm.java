package com.mathkids.app.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.function.Supplier;

public class MenuGameForm extends JFrame {

    // Palette Warna Hijau GameMath (Konsisten)
    private final Color HIJAU_UTAMA = new Color(46, 125, 50);
    private final Color HIJAU_MUDA  = new Color(232, 245, 233);

    private static final String KARTU_MENU = "MENU";
    private static final String KARTU_GAME = "GAME";

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel panelKonten = new JPanel(cardLayout);
    private final JPanel panelGame = new JPanel(new BorderLayout());

    private JLabel lblTitleHeader;
    private JButton btnKembali;
    private boolean sedangMain = false;

    public MenuGameForm() {
        // Menerapkan tema bawaan OS agar komponen UI lebih rapi
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        initComponents();
    }

    private void initComponents() {
        setTitle("GameMath - Menu Permainan");
        setSize(1024, 768);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(HIJAU_MUDA);

        // ==========================================
        // 1. HEADER PANEL
        // ==========================================
        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.setBackground(HIJAU_UTAMA);
        panelHeader.setBorder(new EmptyBorder(20, 30, 20, 30));

        lblTitleHeader = new JLabel("🎮 PILIHAN PERMAINAN MATEMATIKA");
        lblTitleHeader.setFont(new Font("Segoe UI Emoji", Font.BOLD, 28));
        lblTitleHeader.setForeground(Color.WHITE);
        panelHeader.add(lblTitleHeader, BorderLayout.WEST);

        btnKembali = new JButton("Kembali ke Menu Utama");
        btnKembali.setFont(new Font("Segoe UI Emoji", Font.BOLD, 16));
        btnKembali.setBackground(new Color(255, 193, 7)); // Kuning kontras
        btnKembali.setForeground(Color.BLACK);
        btnKembali.setFocusPainted(false);
        btnKembali.setContentAreaFilled(true);
        btnKembali.setOpaque(true);
        btnKembali.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnKembali.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btnKembali.addActionListener(e -> {
            if (sedangMain) {
                kembaliKePilihan();
            } else {
                dispose();
            }
        });
        panelHeader.add(btnKembali, BorderLayout.EAST);
        add(panelHeader, BorderLayout.NORTH);

        // ==========================================
        // 2. KONTEN: kartu menu + kartu game
        // ==========================================
        JPanel panelMenu = new JPanel(new GridLayout(1, 2, 40, 0));
        panelMenu.setBorder(new EmptyBorder(50, 80, 80, 80));
        panelMenu.setOpaque(false);

        panelMenu.add(createGameCard(
                "🎨",
                "Game Visual Math",
                "Hitung, jumlahkan, dan kurangkan buah-buahan lewat gambar yang menyenangkan!",
                new Color(25, 118, 210),
                "Game Visual Math",
                PanelGameVisual::new));

        panelMenu.add(createGameCard(
                "🐍",
                "Snake Math Game",
                "Gerakkan ular dengan tombol panah, makan apel, dan jawab soal matematika supaya ular makin panjang!",
                new Color(230, 81, 0),
                "Snake Math Game",
                PanelGameSnake::new));

        panelKonten.setOpaque(false);
        panelGame.setOpaque(false);
        panelKonten.add(panelMenu, KARTU_MENU);
        panelKonten.add(panelGame, KARTU_GAME);
        add(panelKonten, BorderLayout.CENTER);
    }

    // ==========================================
    // Navigasi antar layar
    // ==========================================
    private void bukaGame(String judul, JPanel game) {
        panelGame.removeAll();
        panelGame.add(game, BorderLayout.CENTER);
        sedangMain = true;
        lblTitleHeader.setText(judul);
        btnKembali.setText("← Kembali ke Pilihan Game");
        cardLayout.show(panelKonten, KARTU_GAME);
        panelGame.revalidate();
        panelGame.repaint();
        game.requestFocusInWindow();
    }

    private void kembaliKePilihan() {
        panelGame.removeAll(); // panel game dilepas -> timer game ikut berhenti
        panelGame.revalidate();
        panelGame.repaint();
        sedangMain = false;
        lblTitleHeader.setText("🎮 PILIHAN PERMAINAN MATEMATIKA");
        btnKembali.setText("Kembali ke Menu Utama");
        cardLayout.show(panelKonten, KARTU_MENU);
    }

    // ==========================================
    // METHOD HELPER: Membuat Kartu Pilihan Game
    // ==========================================
    private JPanel createGameCard(String emoji, String title, String desc, Color themeColor,
                                  String judulGame, Supplier<JPanel> pembuatGame) {
        JPanel panelCard = new JPanel();
        panelCard.setLayout(new BoxLayout(panelCard, BoxLayout.Y_AXIS));
        panelCard.setBackground(Color.WHITE);
        panelCard.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(themeColor, 4, true),
                new EmptyBorder(30, 30, 30, 30)
        ));

        JLabel lblIcon = new JLabel(emoji);
        lblIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 90));
        lblIcon.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        lblIcon.setHorizontalAlignment(SwingConstants.CENTER);
        lblIcon.setVerticalAlignment(SwingConstants.CENTER);
        lblIcon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblTitle.setForeground(themeColor);
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblTitle.setBorder(new EmptyBorder(10, 0, 15, 0));

        JTextArea txtDesc = new JTextArea(desc);
        txtDesc.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        txtDesc.setForeground(Color.BLACK);
        txtDesc.setLineWrap(true);
        txtDesc.setWrapStyleWord(true);
        txtDesc.setOpaque(false);
        txtDesc.setEditable(false);
        txtDesc.setFocusable(false);
        txtDesc.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtDesc.setMaximumSize(new Dimension(500, 120));

        JButton btnMainkan = new JButton("▶ MAINKAN SEKARANG");
        btnMainkan.setFont(new Font("Segoe UI Emoji", Font.BOLD, 20));
        btnMainkan.setBackground(themeColor);
        btnMainkan.setForeground(Color.WHITE); // putih: kontras di atas biru/oranye pekat
        btnMainkan.setFocusPainted(false);
        btnMainkan.setContentAreaFilled(true);
        btnMainkan.setOpaque(true);
        btnMainkan.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        btnMainkan.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnMainkan.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnMainkan.setMaximumSize(new Dimension(350, 60));

        // Buka game yang sesungguhnya (panel baru setiap kali, jadi game selalu mulai dari awal)
        btnMainkan.addActionListener(e -> bukaGame(judulGame, pembuatGame.get()));

        panelCard.add(lblIcon);
        panelCard.add(lblTitle);
        panelCard.add(txtDesc);
        panelCard.add(Box.createVerticalGlue());
        panelCard.add(btnMainkan);

        return panelCard;
    }
}