package com.mathkids.app.view;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Game Visual "Hitung Buah":
 * Anak melihat gambar buah-buahan lalu memilih jawaban yang benar.
 * 3 jenis soal: menghitung, menjumlah (+), dan mengurang (buah dicoret).
 * 10 ronde, 3 nyawa, bonus beruntun (streak), animasi buah melayang.
 *
 * Panel ini mandiri (tidak butuh GameController) agar bisa langsung dipakai.
 */
public class PanelGameVisual extends JPanel {

    private static final int TOTAL_RONDE = 10;
    private static final int NYAWA_AWAL = 3;
    private static final String[] NAMA_BUAH = {"apel", "pisang", "jeruk", "semangka", "anggur"};

    private final Random rnd = new Random();
    private final CanvasBuah canvas = new CanvasBuah();
    private final JButton[] btnOpsi = new JButton[4];
    private final JLabel lblSoal = new JLabel("", SwingConstants.CENTER);
    private final JLabel lblInfo = new JLabel("", SwingConstants.CENTER);
    private final JLabel lblFeedback = new JLabel(" ", SwingConstants.CENTER);

    private int ronde, skor, nyawa, streak, jawabanBenar;
    private boolean menunggu; // true saat jeda setelah menjawab

    public PanelGameVisual() {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(255, 248, 225));

        // ===== Header =====
        JPanel top = new JPanel(new GridLayout(2, 1));
        top.setBackground(new Color(255, 183, 77));
        top.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        lblSoal.setFont(new Font("Comic Sans MS", Font.BOLD, 24));
        lblSoal.setForeground(new Color(62, 39, 35));
        lblInfo.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        lblInfo.setForeground(new Color(62, 39, 35));
        top.add(lblSoal);
        top.add(lblInfo);
        add(top, BorderLayout.NORTH);

        add(canvas, BorderLayout.CENTER);

        // ===== Pilihan jawaban =====
        JPanel bottom = new JPanel(new BorderLayout(0, 6));
        bottom.setOpaque(false);
        bottom.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        JPanel grid = new JPanel(new GridLayout(1, 4, 12, 0));
        grid.setOpaque(false);
        for (int i = 0; i < btnOpsi.length; i++) {
            JButton b = new JButton();
            b.setFont(new Font("Comic Sans MS", Font.BOLD, 32));
            b.setFocusPainted(false);
            b.setBackground(new Color(129, 212, 250));
            b.setPreferredSize(new Dimension(100, 70));
            b.addActionListener(e -> jawab(b));
            btnOpsi[i] = b;
            grid.add(b);
        }
        lblFeedback.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        bottom.add(grid, BorderLayout.CENTER);
        bottom.add(lblFeedback, BorderLayout.SOUTH);
        add(bottom, BorderLayout.SOUTH);

        mulaiGame();
    }

    // ------------------------------------------------------------------
    //  Alur game
    // ------------------------------------------------------------------
    private void mulaiGame() {
        ronde = 0;
        skor = 0;
        nyawa = NYAWA_AWAL;
        streak = 0;
        soalBerikutnya();
    }

    private void soalBerikutnya() {
        ronde++;
        menunggu = false;
        lblFeedback.setText(" ");
        buatSoal();
        perbaruiInfo();
    }

    private void perbaruiInfo() {
        StringBuilder hati = new StringBuilder();
        for (int i = 0; i < nyawa; i++) hati.append("\u2665 ");
        lblInfo.setText("Ronde " + ronde + "/" + TOTAL_RONDE
                + "    Skor: " + skor
                + "    Nyawa: " + (nyawa > 0 ? hati.toString().trim() : "-")
                + (streak >= 2 ? "    Beruntun x" + streak + "!" : ""));
    }

    private void buatSoal() {
        int tingkat = Math.min(ronde, 10);
        int maks = 4 + tingkat / 2 + 2; // 6..11
        int tipe = rnd.nextInt(3);
        int jenis = rnd.nextInt(NAMA_BUAH.length);
        String nama = NAMA_BUAH[jenis];

        List<List<int[]>> kelompok = new ArrayList<>();
        String operator = "";

        if (tipe == 0) { // MENGHITUNG
            int a = 2 + rnd.nextInt(maks - 1);
            List<int[]> grup = new ArrayList<>();
            for (int i = 0; i < a; i++) grup.add(new int[]{jenis, 0});
            // buah pengecoh (jenis lain) supaya anak harus memilah
            int pengecoh = 1 + rnd.nextInt(3);
            for (int i = 0; i < pengecoh; i++) {
                int lain = (jenis + 1 + rnd.nextInt(NAMA_BUAH.length - 1)) % NAMA_BUAH.length;
                grup.add(new int[]{lain, 0});
            }
            Collections.shuffle(grup, rnd);
            kelompok.add(grup);
            jawabanBenar = a;
            lblSoal.setText("Ada berapa " + nama + "?");
        } else if (tipe == 1) { // MENJUMLAH
            int a = 1 + rnd.nextInt(Math.max(2, maks / 2));
            int b = 1 + rnd.nextInt(Math.max(2, maks / 2));
            kelompok.add(grup(jenis, a, 0));
            kelompok.add(grup(jenis, b, 0));
            operator = "+";
            jawabanBenar = a + b;
            lblSoal.setText("Berapa jumlah " + nama + " semuanya?");
        } else { // MENGURANG (buah dicoret = diambil)
            int a = 3 + rnd.nextInt(maks - 2);
            int b = 1 + rnd.nextInt(a - 1);
            List<int[]> grup = grup(jenis, a, 0);
            for (int i = 0; i < b; i++) grup.get(a - 1 - i)[1] = 1; // coret
            kelompok.add(grup);
            jawabanBenar = a - b;
            lblSoal.setText("Ada " + a + " " + nama + ", " + b + " diambil (dicoret). Sisa berapa?");
        }

        canvas.setSoal(kelompok, operator);
        isiOpsi();
    }

    private List<int[]> grup(int jenis, int jumlah, int coret) {
        List<int[]> g = new ArrayList<>();
        for (int i = 0; i < jumlah; i++) g.add(new int[]{jenis, coret});
        return g;
    }

    private void isiOpsi() {
        List<Integer> opsi = new ArrayList<>();
        opsi.add(jawabanBenar);
        int guard = 0;
        while (opsi.size() < 4 && guard++ < 200) {
            int c = jawabanBenar + rnd.nextInt(9) - 4;
            if (c >= 0 && !opsi.contains(c)) opsi.add(c);
        }
        int tambah = jawabanBenar + 5;
        while (opsi.size() < 4) opsi.add(tambah++);
        Collections.shuffle(opsi, rnd);
        for (int i = 0; i < 4; i++) {
            btnOpsi[i].setText(String.valueOf(opsi.get(i)));
            btnOpsi[i].setBackground(new Color(129, 212, 250));
            btnOpsi[i].setEnabled(true);
        }
    }

    private void jawab(JButton dipilih) {
        if (menunggu) return;
        menunggu = true;
        int nilai = Integer.parseInt(dipilih.getText());
        for (JButton b : btnOpsi) b.setEnabled(false);

        if (nilai == jawabanBenar) {
            streak++;
            skor += 10 + Math.min(streak - 1, 5) * 2;
            dipilih.setBackground(new Color(102, 187, 106));
            lblFeedback.setForeground(new Color(46, 125, 50));
            lblFeedback.setText("Hebat! Jawabanmu benar!");
        } else {
            streak = 0;
            nyawa--;
            dipilih.setBackground(new Color(239, 83, 80));
            for (JButton b : btnOpsi) {
                if (b.getText().equals(String.valueOf(jawabanBenar))) {
                    b.setBackground(new Color(102, 187, 106));
                }
            }
            lblFeedback.setForeground(new Color(198, 40, 40));
            lblFeedback.setText("Belum tepat. Jawaban yang benar: " + jawabanBenar);
        }
        perbaruiInfo();

        Timer t = new Timer(1300, e -> {
            if (nyawa <= 0 || ronde >= TOTAL_RONDE) {
                selesai();
            } else {
                soalBerikutnya();
            }
        });
        t.setRepeats(false);
        t.start();
    }

    private void selesai() {
        String bintang;
        int maksSkor = TOTAL_RONDE * 10;
        if (nyawa <= 0) bintang = "Jangan menyerah, coba lagi ya!";
        else if (skor >= maksSkor * 1.2) bintang = "\u2605\u2605\u2605 Luar biasa!";
        else if (skor >= maksSkor * 0.8) bintang = "\u2605\u2605 Bagus sekali!";
        else bintang = "\u2605 Terus berlatih!";

        Object[] pilihan = {"Main Lagi", "Tutup"};
        int p = JOptionPane.showOptionDialog(this,
                (nyawa <= 0 ? "Nyawa habis!" : "Semua ronde selesai!") + "\nSkor akhir: " + skor + "\n" + bintang,
                "Hitung Buah - Selesai", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                null, pilihan, pilihan[0]);
        if (p == 0) {
            mulaiGame();
        } else {
            for (JButton b : btnOpsi) b.setEnabled(false);
            lblFeedback.setForeground(new Color(93, 64, 55));
            lblFeedback.setText("Game selesai. Skor akhir: " + skor);
        }
    }

    // ------------------------------------------------------------------
    //  Kanvas gambar buah
    // ------------------------------------------------------------------
    private static class CanvasBuah extends JPanel {
        private static final int SEL = 78;

        private List<List<int[]>> kelompok = new ArrayList<>();
        private String operator = "";
        private double fase = 0;

        CanvasBuah() {
            setOpaque(false);
            setPreferredSize(new Dimension(700, 330));
            Timer animasi = new Timer(40, e -> {
                fase += 0.12;
                repaint();
            });
            animasi.start();
        }

        void setSoal(List<List<int[]>> kelompok, String operator) {
            this.kelompok = kelompok;
            this.operator = operator;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth(), h = getHeight();
            // meja / alas
            g2.setColor(new Color(255, 236, 179));
            g2.fillRoundRect(10, 10, w - 20, h - 20, 40, 40);
            g2.setColor(new Color(255, 202, 40));
            g2.setStroke(new BasicStroke(4));
            g2.drawRoundRect(10, 10, w - 20, h - 20, 40, 40);

            int n = kelompok.size();
            if (n == 0) {
                g2.dispose();
                return;
            }
            int lebarOp = n > 1 ? 60 : 0;
            int lebarKotak = (w - 40 - lebarOp * (n - 1)) / n;
            int idx = 0;

            for (int gi = 0; gi < n; gi++) {
                int kx = 20 + gi * (lebarKotak + lebarOp);
                List<int[]> grup = kelompok.get(gi);
                int kolom = Math.max(1, lebarKotak / SEL);
                int baris = (int) Math.ceil(grup.size() / (double) kolom);
                int tinggiGrup = baris * SEL;
                int startY = (h - tinggiGrup) / 2;

                for (int i = 0; i < grup.size(); i++) {
                    int r = i / kolom, c = i % kolom;
                    int inRow = Math.min(kolom, grup.size() - r * kolom);
                    int rowStartX = kx + (lebarKotak - inRow * SEL) / 2;
                    double cx = rowStartX + c * SEL + SEL / 2.0;
                    double cy = startY + r * SEL + SEL / 2.0 + Math.sin(fase + idx * 0.7) * 4;
                    int[] item = grup.get(i);
                    gambarBuah(g2, item[0], cx, cy, 52);
                    if (item[1] == 1) coret(g2, cx, cy, 52);
                    idx++;
                }

                if (gi < n - 1) {
                    g2.setColor(new Color(121, 85, 72));
                    g2.setFont(new Font("Comic Sans MS", Font.BOLD, 54));
                    FontMetrics fm = g2.getFontMetrics();
                    int ox = kx + lebarKotak + (lebarOp - fm.stringWidth(operator)) / 2;
                    g2.drawString(operator, ox, h / 2 + fm.getAscent() / 3);
                }
            }
            g2.dispose();
        }

        private void coret(Graphics2D g2, double cx, double cy, double s) {
            g2.setColor(new Color(229, 57, 53));
            g2.setStroke(new BasicStroke(6, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            double r = s / 2 + 2;
            g2.drawLine((int) (cx - r), (int) (cy - r), (int) (cx + r), (int) (cy + r));
            g2.drawLine((int) (cx + r), (int) (cy - r), (int) (cx - r), (int) (cy + r));
        }

        private void gambarBuah(Graphics2D g2, int jenis, double cx, double cy, double s) {
            double r = s / 2;
            // bayangan
            g2.setColor(new Color(0, 0, 0, 30));
            g2.fill(new Ellipse2D.Double(cx - r * 0.8, cy + r * 0.85, r * 1.6, r * 0.3));

            switch (jenis) {
                case 0: // apel
                    g2.setColor(new Color(229, 57, 53));
                    g2.fill(new Ellipse2D.Double(cx - r, cy - r * 0.8, s, s * 0.92));
                    g2.setColor(new Color(255, 255, 255, 110));
                    g2.fill(new Ellipse2D.Double(cx - r * 0.55, cy - r * 0.5, r * 0.4, r * 0.3));
                    g2.setColor(new Color(93, 64, 55));
                    g2.setStroke(new BasicStroke(3, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g2.drawLine((int) cx, (int) (cy - r * 0.7), (int) (cx + 3), (int) (cy - r * 1.1));
                    g2.setColor(new Color(67, 160, 71));
                    g2.fill(new Ellipse2D.Double(cx + 2, cy - r * 1.15, r * 0.55, r * 0.3));
                    break;
                case 1: // pisang
                    g2.setColor(new Color(253, 216, 53));
                    g2.setStroke(new BasicStroke((float) (s * 0.28), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g2.draw(new Arc2D.Double(cx - r, cy - r * 1.1, s, s * 1.1, 200, 140, Arc2D.OPEN));
                    g2.setColor(new Color(121, 85, 72));
                    g2.setStroke(new BasicStroke(4, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g2.drawLine((int) (cx - r * 0.95), (int) (cy - r * 0.25), (int) (cx - r * 1.0), (int) (cy - r * 0.45));
                    break;
                case 2: // jeruk
                    g2.setColor(new Color(251, 140, 0));
                    g2.fill(new Ellipse2D.Double(cx - r, cy - r, s, s));
                    g2.setColor(new Color(255, 255, 255, 100));
                    g2.fill(new Ellipse2D.Double(cx - r * 0.55, cy - r * 0.6, r * 0.4, r * 0.3));
                    g2.setColor(new Color(56, 142, 60));
                    g2.fill(new Ellipse2D.Double(cx - 4, cy - r - 2, 12, 7));
                    break;
                case 3: // semangka (potongan setengah lingkaran)
                    g2.setColor(new Color(46, 125, 50));
                    g2.fill(new Arc2D.Double(cx - r, cy - r * 1.0, s, s * 1.1, 180, 180, Arc2D.CHORD));
                    g2.setColor(new Color(239, 83, 80));
                    g2.fill(new Arc2D.Double(cx - r * 0.85, cy - r * 0.9, s * 0.85, s * 0.95, 180, 180, Arc2D.CHORD));
                    g2.setColor(new Color(33, 33, 33));
                    for (int i = -1; i <= 1; i++) {
                        g2.fill(new Ellipse2D.Double(cx + i * r * 0.4 - 2, cy - r * 0.2 + Math.abs(i) * 4, 4, 7));
                    }
                    break;
                default: // anggur
                    g2.setColor(new Color(123, 31, 162));
                    double d = s * 0.3;
                    for (int row = 0; row < 3; row++) {
                        int cnt = 3 - row;
                        for (int k = 0; k < cnt; k++) {
                            double gx = cx - (cnt - 1) * d / 2 + k * d;
                            double gy = cy - r * 0.35 + row * d * 0.85;
                            g2.setColor(new Color(142, 36, 170));
                            g2.fill(new Ellipse2D.Double(gx - d / 2, gy - d / 2, d, d));
                            g2.setColor(new Color(255, 255, 255, 90));
                            g2.fill(new Ellipse2D.Double(gx - d * 0.3, gy - d * 0.3, d * 0.25, d * 0.25));
                        }
                    }
                    g2.setColor(new Color(93, 64, 55));
                    g2.setStroke(new BasicStroke(3));
                    g2.drawLine((int) cx, (int) (cy - r * 0.6), (int) cx, (int) (cy - r * 1.0));
                    g2.setColor(new Color(67, 160, 71));
                    g2.fill(new Ellipse2D.Double(cx + 1, cy - r * 1.05, r * 0.5, r * 0.3));
                    break;
            }
        }
    }
}