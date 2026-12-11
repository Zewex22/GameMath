package com.mathkids.app;

import com.mathkids.app.service.SyncService;
import com.mathkids.app.view.LoginForm;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class main {
    public static void main(String[] args) {
        // 1. Atur Tampilan Antarmuka (Look and Feel)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        // 2. Jalankan Sinkronisasi Data Offline ke Online di Background Thread
        new Thread(() -> {
            SyncService.sinkronkanDataOfflineKeOnline();
        }).start();

        // 3. Tampilkan Form Login Utama
        SwingUtilities.invokeLater(() -> {
            LoginForm loginForm = new LoginForm();
            loginForm.setVisible(true);
        });
    }
}