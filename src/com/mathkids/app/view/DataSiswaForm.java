package com.mathkids.app.view;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DataSiswaForm extends JFrame {

    // Deklarasi Komponen Form
    private JTextField txtNis;
    private JTextField txtNama;
    private JComboBox<String> cmbKelas;
    private JComboBox<String> cmbGender;
    private JButton btnSimpan;
    private JButton btnHapus;
    private JButton btnKembali;
    
    private JTable tableSiswa;
    private DefaultTableModel tableModel;

    public DataSiswaForm() {
        // Menerapkan tema bawaan OS (Windows/Mac/Linux) seperti standar NetBeans
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        initComponents();
    }

    private void initComponents() {
        setTitle("Kelola Data Siswa");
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
                BorderFactory.createEtchedBorder(), "Form Data Siswa", TitledBorder.LEFT, TitledBorder.TOP));
        panelForm.setPreferredSize(new Dimension(300, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 0; 
        gbc.gridy = 0;
        gbc.weightx = 1.0;

        // Input NIS
        panelForm.add(new JLabel("NIS / Username:"), gbc);
        gbc.gridy++;
        txtNis = new JTextField();
        panelForm.add(txtNis, gbc);

        // Input Nama Lengkap
        gbc.gridy++;
        panelForm.add(new JLabel("Nama Lengkap:"), gbc);
        gbc.gridy++;
        txtNama = new JTextField();
        panelForm.add(txtNama, gbc);

        // Input Kelas
        gbc.gridy++;
        panelForm.add(new JLabel("Kelas:"), gbc);
        gbc.gridy++;
        cmbKelas = new JComboBox<>(new String[]{"Kelas 1", "Kelas 2", "Kelas 3", "Kelas 4", "Kelas 5", "Kelas 6"});
        panelForm.add(cmbKelas, gbc);

        // Input Jenis Kelamin
        gbc.gridy++;
        panelForm.add(new JLabel("Jenis Kelamin:"), gbc);
        gbc.gridy++;
        cmbGender = new JComboBox<>(new String[]{"Laki-Laki", "Perempuan"});
        panelForm.add(cmbGender, gbc);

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
        // 3. CENTER PANEL (Tabel Data Siswa)
        // ==========================================
        JPanel panelTabel = new JPanel(new BorderLayout());
        panelTabel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Daftar Siswa", TitledBorder.LEFT, TitledBorder.TOP));

        String[] kolom = {"NIS", "Nama Lengkap", "Kelas", "L/P"};
        tableModel = new DefaultTableModel(kolom, 0);
        tableSiswa = new JTable(tableModel);

        // Mengatur lebar kolom tabel standar
        tableSiswa.getColumnModel().getColumn(0).setPreferredWidth(100);
        tableSiswa.getColumnModel().getColumn(1).setPreferredWidth(250);
        tableSiswa.getColumnModel().getColumn(2).setPreferredWidth(100);
        tableSiswa.getColumnModel().getColumn(3).setPreferredWidth(100);

        // Data dummy standar
        tableModel.addRow(new Object[]{"1001", "Budi Santoso", "Kelas 3", "Laki-Laki"});
        tableModel.addRow(new Object[]{"1002", "Siti Aminah", "Kelas 3", "Perempuan"});

        JScrollPane scrollTabel = new JScrollPane(tableSiswa);
        panelTabel.add(scrollTabel, BorderLayout.CENTER);

        add(panelTabel, BorderLayout.CENTER);

        // Memberi margin tepi pada keseluruhan frame utama
        ((JPanel)getContentPane()).setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
    }
}