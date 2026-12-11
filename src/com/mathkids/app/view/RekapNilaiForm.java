package com.mathkids.app.view;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class RekapNilaiForm extends JFrame {

    // Deklarasi Komponen Form
    private JComboBox<String> cmbKelas;
    private JComboBox<String> cmbMateri;
    private JButton btnFilter;
    private JButton btnCetak;
    private JButton btnKembali;
    
    private JTable tableNilai;
    private DefaultTableModel tableModel;

    public RekapNilaiForm() {
        // Menerapkan tema bawaan OS (Windows/Mac/Linux) seperti standar NetBeans
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        initComponents();
    }

    private void initComponents() {
        setTitle("Rekapitulasi Nilai Siswa");
        setSize(850, 500); // Ukuran standar desktop
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ==========================================
        // 1. TOP PANEL (Tombol Kembali)
        // ==========================================
        JPanel panelTop = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnKembali = new JButton("Kembali");
        btnKembali.addActionListener(e -> this.dispose());
        panelTop.add(btnKembali);
        add(panelTop, BorderLayout.NORTH);

        // ==========================================
        // 2. WEST PANEL (Filter & Aksi)
        // ==========================================
        JPanel panelFilter = new JPanel(new GridBagLayout());
        panelFilter.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Filter & Aksi", TitledBorder.LEFT, TitledBorder.TOP));
        panelFilter.setPreferredSize(new Dimension(260, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 0; 
        gbc.gridy = 0;
        gbc.weightx = 1.0;

        // Filter Kelas
        panelFilter.add(new JLabel("Pilih Kelas:"), gbc);
        gbc.gridy++;
        cmbKelas = new JComboBox<>(new String[]{"Semua Kelas", "Kelas 1", "Kelas 2", "Kelas 3", "Kelas 4", "Kelas 5", "Kelas 6"});
        panelFilter.add(cmbKelas, gbc);

        // Filter Kategori Materi
        gbc.gridy++;
        panelFilter.add(new JLabel("Materi Soal:"), gbc);
        gbc.gridy++;
        cmbMateri = new JComboBox<>(new String[]{"Semua Materi", "Penjumlahan", "Pengurangan", "Perkalian", "Pembagian"});
        panelFilter.add(cmbMateri, gbc);

        // Tombol Terapkan Filter
        gbc.gridy++;
        gbc.insets = new Insets(15, 5, 5, 5);
        btnFilter = new JButton("Terapkan Filter");
        panelFilter.add(btnFilter, gbc);

        // Tombol Cetak Laporan
        gbc.gridy++;
        gbc.insets = new Insets(5, 5, 5, 5);
        btnCetak = new JButton("Cetak PDF");
        panelFilter.add(btnCetak, gbc);

        // Spacer untuk mendorong elemen ke atas
        gbc.gridy++;
        gbc.weighty = 1.0;
        panelFilter.add(new JLabel(""), gbc);

        add(panelFilter, BorderLayout.WEST);

        // ==========================================
        // 3. CENTER PANEL (Tabel Data Nilai)
        // ==========================================
        JPanel panelTabel = new JPanel(new BorderLayout());
        panelTabel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Data Hasil Belajar", TitledBorder.LEFT, TitledBorder.TOP));

        String[] kolom = {"NIS", "Nama Siswa", "Kelas", "Materi", "Skor", "Status"};
        tableModel = new DefaultTableModel(kolom, 0);
        tableNilai = new JTable(tableModel);

        // Mengatur lebar kolom standar
        tableNilai.getColumnModel().getColumn(0).setPreferredWidth(70);  // NIS
        tableNilai.getColumnModel().getColumn(1).setPreferredWidth(200); // Nama
        tableNilai.getColumnModel().getColumn(2).setPreferredWidth(80);  // Kelas
        tableNilai.getColumnModel().getColumn(3).setPreferredWidth(110); // Materi
        tableNilai.getColumnModel().getColumn(4).setPreferredWidth(60);  // Skor
        tableNilai.getColumnModel().getColumn(5).setPreferredWidth(90);  // Status

        // Membuat isi kolom Skor dan Status Rata Tengah
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        tableNilai.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
        tableNilai.getColumnModel().getColumn(5).setCellRenderer(centerRenderer);

        // Dummy Data standar
        tableModel.addRow(new Object[]{"1001", "Budi Santoso", "Kelas 3", "Penjumlahan", "90", "Lulus"});
        tableModel.addRow(new Object[]{"1002", "Siti Aminah", "Kelas 3", "Pengurangan", "100", "Lulus"});
        tableModel.addRow(new Object[]{"1003", "Andi Irawan", "Kelas 4", "Perkalian", "50", "Remedial"});

        JScrollPane scrollTabel = new JScrollPane(tableNilai);
        panelTabel.add(scrollTabel, BorderLayout.CENTER);

        add(panelTabel, BorderLayout.CENTER);

        // Memberi margin tepi pada keseluruhan frame utama
        ((JPanel)getContentPane()).setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
    }
}