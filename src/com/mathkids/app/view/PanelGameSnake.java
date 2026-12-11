package com.mathkids.app.view;

import com.mathkids.app.controller.GameController;
import com.mathkids.app.model.Soal;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Random;

/**
 * Math Snake:
 * - Ular benar-benar bergerak (panah keyboard) dan makan apel.
 * - Jawab soal matematika dengan benar -> ular bertambah panjang (+2).
 * - Jawab salah -> ular memendek (-2, minimal 3 segmen).
 * - Nabrak dinding / badan sendiri -> Game Over, tekan "MAIN ULANG".
 */
public class PanelGameSnake extends JPanel {
    private final GameController gameCtrl;
    private final CanvasSnake canvasSnake;
    private final JTextField txtJawaban;
    private final JLabel lblSoalText;
    private final JLabel lblSkor;
    private final JLabel lblFeedback;
    private final JButton btnJawab;
    private final JButton btnUlang;
    private Timer timerFeedback;
    private boolean soalHabis = false;
    private boolean sesiTersimpan = false;

    public PanelGameSnake() {
        this.gameCtrl = new GameController();
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(34, 49, 63));

        canvasSnake = new CanvasSnake(this::perbaruiSkor);
        add(canvasSnake, BorderLayout.CENTER);

        // ===== Header =====
        JPanel panelTop = new JPanel(new GridLayout(2, 1));
        panelTop.setBackground(new Color(44, 62, 80));
        panelTop.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        lblSoalText = new JLabel("Math Snake: Jawab Soal!", SwingConstants.CENTER);
        lblSoalText.setFont(new Font("Comic Sans MS", Font.BOLD, 22));
        lblSoalText.setForeground(Color.WHITE);

        lblSkor = new JLabel("", SwingConstants.CENTER);
        lblSkor.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        lblSkor.setForeground(new Color(46, 204, 113));

        panelTop.add(lblSoalText);
        panelTop.add(lblSkor);
        add(panelTop, BorderLayout.NORTH);

        // ===== Kontrol bawah =====
        JPanel panelBottom = new JPanel(new GridLayout(2, 1));
        panelBottom.setBackground(new Color(44, 62, 80));

        JPanel rowInput = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 6));
        rowInput.setOpaque(false);
        JLabel lblJ = new JLabel("Jawaban:");
        lblJ.setForeground(Color.WHITE);
        lblJ.setFont(new Font("SansSerif", Font.BOLD, 16));
        txtJawaban = new JTextField(5);
        txtJawaban.setFont(new Font("SansSerif", Font.BOLD, 20));
        txtJawaban.setHorizontalAlignment(JTextField.CENTER);
        btnJawab = new JButton("JAWAB & BIKIN ULAR PANJANG");
        btnJawab.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnJawab.setBackground(new Color(46, 204, 113));
        btnJawab.setForeground(Color.WHITE);
        btnJawab.setFocusPainted(false);
        btnUlang = new JButton("MAIN ULANG");
        btnUlang.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnUlang.setFocusPainted(false);

        rowInput.add(lblJ);
        rowInput.add(txtJawaban);
        rowInput.add(btnJawab);
        rowInput.add(btnUlang);

        lblFeedback = new JLabel("Tekan tombol panah untuk mulai. Makan apel & jawab soal!", SwingConstants.CENTER);
        lblFeedback.setFont(new Font("Comic Sans MS", Font.BOLD, 14));
        lblFeedback.setForeground(new Color(241, 196, 15));

        panelBottom.add(rowInput);
        panelBottom.add(lblFeedback);
        add(panelBottom, BorderLayout.SOUTH);

        // ===== Kontrol keyboard (panah) =====
        pasangPanah(canvasSnake, JComponent.WHEN_IN_FOCUSED_WINDOW);
        pasangPanah(txtJawaban, JComponent.WHEN_FOCUSED); // supaya panah kiri/kanan tidak menggeser kursor

        // ===== Aksi =====
        gameCtrl.mulaiSesiGame("Ular");
        updateSoal();
        perbaruiSkor();

        btnJawab.addActionListener(e -> prosesJawabanSnake());
        txtJawaban.addActionListener(e -> prosesJawabanSnake()); // Enter
        btnUlang.addActionListener(e -> {
            canvasSnake.resetGame();
            perbaruiSkor();
            tampilFeedback("Tekan tombol panah untuk mulai!", new Color(241, 196, 15));
            txtJawaban.requestFocusInWindow();
        });

        SwingUtilities.invokeLater(() -> txtJawaban.requestFocusInWindow());
    }

    private void pasangPanah(JComponent c, int kondisi) {
        bind(c, kondisi, KeyEvent.VK_UP, 0, -1);
        bind(c, kondisi, KeyEvent.VK_DOWN, 0, 1);
        bind(c, kondisi, KeyEvent.VK_LEFT, -1, 0);
        bind(c, kondisi, KeyEvent.VK_RIGHT, 1, 0);
    }

    private void bind(JComponent c, int kondisi, int keyCode, int dx, int dy) {
        String nama = "arah-" + keyCode;
        c.getInputMap(kondisi).put(KeyStroke.getKeyStroke(keyCode, 0), nama);
        c.getActionMap().put(nama, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                canvasSnake.ubahArah(dx, dy);
            }
        });
    }

    private void updateSoal() {
        Soal s = gameCtrl.getSoalSekarang();
        if (s != null) {
            lblSoalText.setText("Soal Snake: " + s.getTeksSoal());
        } else if (!soalHabis) {
            soalHabis = true;
            lblSoalText.setText("Semua soal selesai! Skor Akhir: " + gameCtrl.getTotalSkor());
            txtJawaban.setEnabled(false);
            btnJawab.setEnabled(false);
            if (!sesiTersimpan) {
                sesiTersimpan = true;
                gameCtrl.selesaikanDanSimpanSesi(1, "Math Snake", 1);
            }
            tampilFeedback("Soal habis! Terus main sampai ular kamu paling panjang 🐍", new Color(52, 152, 219));
        }
    }

    private void prosesJawabanSnake() {
        if (soalHabis) return;
        String input = txtJawaban.getText().trim();
        if (input.isEmpty()) return;

        boolean benar = gameCtrl.jawabSoal(input, 5);
        if (benar) {
            canvasSnake.tambahPanjangUlar(2);
            tampilFeedback("Hore! Jawaban benar, ular bertambah panjang! 🐍", new Color(46, 204, 113));
        } else {
            canvasSnake.kurangiPanjangUlar(2);
            tampilFeedback("Aduh! Jawaban salah, ular memendek!", new Color(231, 76, 60));
        }
        txtJawaban.setText("");
        perbaruiSkor();
        updateSoal();
        txtJawaban.requestFocusInWindow();
    }

    private void perbaruiSkor() {
        lblSkor.setText("Panjang Ular: " + canvasSnake.getPanjangUlar()
                + " Segmen   |   Apel: " + canvasSnake.getJumlahApel()
                + "   |   Skor Soal: " + gameCtrl.getTotalSkor());
        if (canvasSnake.isGameOver()) {
            tampilFeedback("GAME OVER! Tekan MAIN ULANG untuk coba lagi.", new Color(231, 76, 60));
        }
    }

    private void tampilFeedback(String teks, Color warna) {
        lblFeedback.setText(teks);
        lblFeedback.setForeground(warna);
        if (timerFeedback != null) timerFeedback.stop();
        timerFeedback = new Timer(3000, e -> {
            if (!canvasSnake.isGameOver()) {
                lblFeedback.setText("Panah: gerak  |  Enter: kirim jawaban");
                lblFeedback.setForeground(new Color(189, 195, 199));
            }
        });
        timerFeedback.setRepeats(false);
        timerFeedback.start();
    }

    // =====================================================================
    //  Canvas Ular
    // =====================================================================
    private static class CanvasSnake extends JPanel {
        private static final int KOLOM = 24;
        private static final int BARIS = 15;
        private static final int SEL = 28;
        private static final int MIN_PANJANG = 3;

        private final LinkedList<Point> tubuhUlar = new LinkedList<>();
        private final ArrayDeque<Point> antrianArah = new ArrayDeque<>();
        private final Random rnd = new Random();
        private final Runnable onBerubah;
        private final Timer timerGerak;

        private Point apel;
        private int dx = 1, dy = 0;
        private int pertumbuhanTertunda = 0;
        private int jumlahApel = 0;
        private boolean mulai = false;
        private boolean gameOver = false;

        CanvasSnake(Runnable onBerubah) {
            this.onBerubah = onBerubah;
            setPreferredSize(new Dimension(KOLOM * SEL, BARIS * SEL));
            setBackground(new Color(34, 49, 63));
            timerGerak = new Timer(130, e -> gerak());
            resetGame();
        }

        void resetGame() {
            timerGerak.stop();
            tubuhUlar.clear();
            antrianArah.clear();
            int startX = 6, startY = BARIS / 2;
            for (int i = 0; i < MIN_PANJANG; i++) {
                tubuhUlar.add(new Point(startX - i, startY));
            }
            dx = 1;
            dy = 0;
            pertumbuhanTertunda = 0;
            jumlahApel = 0;
            mulai = false;
            gameOver = false;
            letakkanApel();
            repaint();
        }

        void ubahArah(int ndx, int ndy) {
            if (gameOver) return;
            // arah acuan = arah terakhir yang sudah/akan dijalankan
            int refX = antrianArah.isEmpty() ? dx : antrianArah.peekLast().x;
            int refY = antrianArah.isEmpty() ? dy : antrianArah.peekLast().y;
            if (ndx == -refX && ndy == -refY) return; // tidak boleh putar balik
            if (ndx == refX && ndy == refY && mulai) return;
            if (antrianArah.size() < 2) antrianArah.add(new Point(ndx, ndy));
            if (!mulai) {
                mulai = true;
                timerGerak.start();
            }
        }

        void tambahPanjangUlar(int n) {
            pertumbuhanTertunda += n;
            repaint();
        }

        void kurangiPanjangUlar(int n) {
            pertumbuhanTertunda = 0;
            for (int i = 0; i < n && tubuhUlar.size() > MIN_PANJANG; i++) {
                tubuhUlar.removeLast();
            }
            repaint();
        }

        int getPanjangUlar() {
            return tubuhUlar.size();
        }

        int getJumlahApel() {
            return jumlahApel;
        }

        boolean isGameOver() {
            return gameOver;
        }

        private void letakkanApel() {
            Point p;
            do {
                p = new Point(rnd.nextInt(KOLOM), rnd.nextInt(BARIS));
            } while (tubuhUlar.contains(p));
            apel = p;
        }

        private void gerak() {
            if (!antrianArah.isEmpty()) {
                Point d = antrianArah.poll();
                dx = d.x;
                dy = d.y;
            }
            Point kepala = tubuhUlar.getFirst();
            Point baru = new Point(kepala.x + dx, kepala.y + dy);

            boolean tumbuh = pertumbuhanTertunda > 0;
            boolean makanApel = baru.equals(apel);

            // tabrak dinding
            if (baru.x < 0 || baru.y < 0 || baru.x >= KOLOM || baru.y >= BARIS) {
                akhiri();
                return;
            }
            // tabrak badan (ekor boleh dilewati kalau ekor ikut bergerak)
            int batas = (tumbuh || makanApel) ? tubuhUlar.size() : tubuhUlar.size() - 1;
            for (int i = 0; i < batas; i++) {
                if (tubuhUlar.get(i).equals(baru)) {
                    akhiri();
                    return;
                }
            }

            tubuhUlar.addFirst(baru);
            if (makanApel) {
                jumlahApel++;
                letakkanApel();
            } else if (tumbuh) {
                pertumbuhanTertunda--;
            } else {
                tubuhUlar.removeLast();
            }
            onBerubah.run();
            repaint();
        }

        private void akhiri() {
            gameOver = true;
            mulai = false;
            timerGerak.stop();
            onBerubah.run();
            repaint();
        }

        // ------------------------------ Gambar ------------------------------
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // papan di tengah
            int lebar = KOLOM * SEL, tinggi = BARIS * SEL;
            int ox = (getWidth() - lebar) / 2, oy = (getHeight() - tinggi) / 2;
            g2.translate(ox, oy);

            // papan kotak-kotak
            for (int r = 0; r < BARIS; r++) {
                for (int c = 0; c < KOLOM; c++) {
                    g2.setColor(((r + c) % 2 == 0) ? new Color(39, 174, 96, 60) : new Color(46, 204, 113, 40));
                    g2.fillRect(c * SEL, r * SEL, SEL, SEL);
                }
            }
            g2.setColor(new Color(236, 240, 241, 120));
            g2.setStroke(new BasicStroke(3));
            g2.drawRect(0, 0, lebar, tinggi);

            gambarApel(g2);
            gambarUlar(g2);

            if (!mulai && !gameOver) {
                overlay(g2, lebar, tinggi, "Tekan tombol PANAH untuk mulai", new Color(255, 255, 255));
            } else if (gameOver) {
                overlay(g2, lebar, tinggi, "GAME OVER  -  Panjang: " + tubuhUlar.size(), new Color(255, 120, 110));
            }
            g2.dispose();
        }

        private void overlay(Graphics2D g2, int w, int h, String teks, Color warna) {
            g2.setColor(new Color(0, 0, 0, 140));
            g2.fillRoundRect(w / 2 - 230, h / 2 - 32, 460, 64, 24, 24);
            g2.setFont(new Font("Comic Sans MS", Font.BOLD, 22));
            g2.setColor(warna);
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(teks, (w - fm.stringWidth(teks)) / 2, h / 2 + fm.getAscent() / 2 - 2);
        }

        private void gambarApel(Graphics2D g2) {
            int x = apel.x * SEL, y = apel.y * SEL;
            g2.setColor(new Color(231, 76, 60));
            g2.fillOval(x + 3, y + 5, SEL - 6, SEL - 7);
            g2.setColor(new Color(255, 255, 255, 120));
            g2.fillOval(x + 8, y + 9, 6, 6);
            g2.setColor(new Color(110, 70, 30));
            g2.setStroke(new BasicStroke(2));
            g2.drawLine(x + SEL / 2, y + 6, x + SEL / 2 + 2, y + 1);
            g2.setColor(new Color(39, 174, 96));
            g2.fillOval(x + SEL / 2 + 1, y + 1, 8, 5);
        }

        private void gambarUlar(Graphics2D g2) {
            int n = tubuhUlar.size();
            for (int i = n - 1; i >= 0; i--) {
                Point p = tubuhUlar.get(i);
                int x = p.x * SEL, y = p.y * SEL;
                float t = n <= 1 ? 0f : (float) i / (n - 1); // 0 = kepala, 1 = ekor
                Color warna = new Color(
                        (int) (46 - 10 * t), (int) (204 - 60 * t), (int) (113 - 20 * t));
                int ukuran = SEL - 2 - (int) (4 * t);
                int off = (SEL - ukuran) / 2;
                g2.setColor(warna);
                g2.fillRoundRect(x + off, y + off, ukuran, ukuran, 12, 12);
                if (i == 0) {
                    g2.setColor(new Color(46, 204, 113));
                    g2.fillRoundRect(x + 1, y + 1, SEL - 2, SEL - 2, 14, 14);
                    gambarMata(g2, x + SEL / 2.0, y + SEL / 2.0);
                } else if (i % 2 == 0) {
                    g2.setColor(new Color(255, 255, 255, 40));
                    g2.fillOval(x + SEL / 2 - 3, y + SEL / 2 - 3, 6, 6);
                }
            }
        }

        private void gambarMata(Graphics2D g2, double cx, double cy) {
            double px = -dy, py = dx; // tegak lurus arah
            for (int s = -1; s <= 1; s += 2) {
                double ex = cx + dx * 5 + px * 6 * s;
                double ey = cy + dy * 5 + py * 6 * s;
                g2.setColor(Color.WHITE);
                g2.fillOval((int) (ex - 4), (int) (ey - 4), 8, 8);
                g2.setColor(Color.BLACK);
                g2.fillOval((int) (ex + dx * 1.5 - 2), (int) (ey + dy * 1.5 - 2), 4, 4);
            }
            // lidah kecil
            g2.setColor(new Color(231, 76, 60));
            g2.setStroke(new BasicStroke(2));
            int tx = (int) (cx + dx * 13), ty = (int) (cy + dy * 13);
            g2.drawLine((int) (cx + dx * 9), (int) (cy + dy * 9), tx, ty);
        }
    }
}