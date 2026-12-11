package com.mathkids.app.view;

import com.mathkids.app.config.DatabaseConnection;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginForm extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    // Palette Warna Hijau GameMath
    private final Color HIJAU_UTAMA = new Color(46, 125, 50);      // Dark Emerald Green
    private final Color HIJAU_MUDA  = new Color(232, 245, 233);    // Soft Mint Green Background
    private final Color HIJAU_TEKS  = new Color(27, 94, 32);       // Dark Green Text
    private final Color HIJAU_HOVER = new Color(56, 142, 60);      // Slightly Lighter Green for Button

    public LoginForm() {
        initComponents();
    }

    private void initComponents() {
        setTitle("GameMath - Login System (Offline Mode)");
        setSize(420, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 1. Header Panel (Hijau Utama)
        JPanel panelHeader = new JPanel();
        panelHeader.setBackground(HIJAU_UTAMA);
        panelHeader.setBorder(new EmptyBorder(15, 10, 15, 10));

        JLabel lblTitle = new JLabel("LOGIN GAMEMATH");
        lblTitle.setFont(new Font("Comic Sans MS", Font.BOLD, 22));
        lblTitle.setForeground(Color.WHITE);
        panelHeader.add(lblTitle);

        // 2. Form Panel (Background Hijau Mint Soft)
        JPanel panelForm = new JPanel(new GridLayout(3, 2, 12, 15));
        panelForm.setBackground(HIJAU_MUDA);
        panelForm.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(HIJAU_UTAMA, 1),
                new EmptyBorder(25, 35, 25, 35)
        ));

        // Label Username
        JLabel lblUser = new JLabel("Username:");
        lblUser.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblUser.setForeground(HIJAU_TEKS);
        panelForm.add(lblUser);

        // Input Username
        txtUsername = new JTextField();
        txtUsername.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtUsername.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(HIJAU_UTAMA, 1),
                new EmptyBorder(5, 8, 5, 8)
        ));
        panelForm.add(txtUsername);

        // Label Password
        JLabel lblPass = new JLabel("Password:");
        lblPass.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblPass.setForeground(HIJAU_TEKS);
        panelForm.add(lblPass);

        // Input Password
        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(HIJAU_UTAMA, 1),
                new EmptyBorder(5, 8, 5, 8)
        ));
        panelForm.add(txtPassword);

        // Tombol Login (Hijau Utama dengan Teks Putih)
        btnLogin = new JButton("LOGIN");
        btnLogin.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnLogin.setBackground(HIJAU_UTAMA);
        btnLogin.setForeground(HIJAU_TEKS);
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));

        // Efek Hover Tombol Login
        btnLogin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnLogin.setBackground(HIJAU_HOVER);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnLogin.setBackground(HIJAU_UTAMA);
            }
        });

        panelForm.add(new JLabel()); // Spacer / Placeholder
        panelForm.add(btnLogin);

        // Memasukkan Panel ke Frame
        add(panelHeader, BorderLayout.NORTH);
        add(panelForm, BorderLayout.CENTER);

        // Shortcut Enter & Klik Tombol
        btnLogin.addActionListener(e -> prosesLogin());
        txtPassword.addActionListener(e -> prosesLogin());
    }

    private void prosesLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username dan Password harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String inputHash = hashSHA256(password);

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM pengguna WHERE username = ?")) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String storedHash = rs.getString("password_hash");

                    if (inputHash.equalsIgnoreCase(storedHash) || password.equals(storedHash)) {
                        String nama = rs.getString("nama_lengkap");
                        String peran = rs.getString("peran");

                        JOptionPane.showMessageDialog(this, "Selamat Datang, " + nama + " (" + peran + ")");
                        this.dispose();

                        // Buka Main Dashboard Teacher
                        new MainTeacherFrame().setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog(this, "Username atau Password salah!", "Login Gagal", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Username atau Password salah!", "Login Gagal", JOptionPane.ERROR_MESSAGE);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error Database: " + e.getMessage(), "Error Database", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String hashSHA256(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(input.getBytes("UTF-8"));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception ex) {
            return input;
        }
    }
}