package com.mathkids.app.view;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class BankSoalForm extends JFrame {

    private JTable tableSoal;
    private DefaultTableModel tableModel;
    
    // Deklarasi Komponen Form
    private JComboBox<String> cmbKategori;
    private JTextArea txtSoal;
    private JTextField txtJawaban;
    private JButton btnSimpan;
    private JButton btnHapus;
    private JButton btnKembali;

    public BankSoalForm() {
        // Menerapkan tema bawaan OS (Windows/Mac/Linux) seperti standar NetBeans
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        initComponents();
    }

    private void initComponents() {
        setTitle("Kelola Bank Soal");
        setSize(800, 500); // Ukuran standar desktop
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
        // 2. WEST PANEL (Form Input)
        // ==========================================
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Form Data Soal", TitledBorder.LEFT, TitledBorder.TOP));
        panelForm.setPreferredSize(new Dimension(300, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 0; 
        gbc.gridy = 0;
        gbc.weightx = 1.0;

        // Kategori Soal
        panelForm.add(new JLabel("Kategori Soal:"), gbc);
        gbc.gridy++;
        cmbKategori = new JComboBox<>(new String[]{"Penjumlahan", "Pengurangan", "Perkalian", "Pembagian"});
        panelForm.add(cmbKategori, gbc);

        // Teks Pertanyaan
        gbc.gridy++;
        panelForm.add(new JLabel("Teks Pertanyaan:"), gbc);
        gbc.gridy++;
        txtSoal = new JTextArea(4, 20);
        txtSoal.setLineWrap(true);
        JScrollPane scrollSoal = new JScrollPane(txtSoal);
        panelForm.add(scrollSoal, gbc);

        // Kunci Jawaban
        gbc.gridy++;
        panelForm.add(new JLabel("Kunci Jawaban:"), gbc);
        gbc.gridy++;
        txtJawaban = new JTextField();
        panelForm.add(txtJawaban, gbc);

        // Panel Tombol Aksi (Simpan & Hapus)
        gbc.gridy++;
        gbc.insets = new Insets(15, 5, 5, 5);
        JPanel panelAksi = new JPanel(new GridLayout(1, 2, 5, 0));
        btnSimpan = new JButton("Simpan");
        btnHapus = new JButton("Hapus");
        panelAksi.add(btnSimpan);
        panelAksi.add(btnHapus);
        panelForm.add(panelAksi, gbc);

        // Spacer untuk mendorong form ke atas
        gbc.gridy++;
        gbc.weighty = 1.0;
        panelForm.add(new JLabel(""), gbc);

        add(panelForm, BorderLayout.WEST);

        // ==========================================
        // 3. CENTER PANEL (Tabel Data)
        // ==========================================
        JPanel panelTabel = new JPanel(new BorderLayout());
        panelTabel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Daftar Bank Soal", TitledBorder.LEFT, TitledBorder.TOP));

        String[] kolom = {"ID", "Kategori", "Pertanyaan", "Jawaban"};
        tableModel = new DefaultTableModel(kolom, 0);
        tableSoal = new JTable(tableModel);

        // Data dummy standar
        tableModel.addRow(new Object[]{"1", "Penjumlahan", "3 + 2 = ?", "5"});
        tableModel.addRow(new Object[]{"2", "Pengurangan", "10 - 4 = ?", "6"});

        JScrollPane scrollTabel = new JScrollPane(tableSoal);
        panelTabel.add(scrollTabel, BorderLayout.CENTER);

        add(panelTabel, BorderLayout.CENTER);
        
        // Memberi margin tepi pada keseluruhan frame utama
        ((JPanel)getContentPane()).setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
    }
}