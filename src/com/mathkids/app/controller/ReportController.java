package com.mathkids.app.controller;

import javax.swing.JOptionPane;

public class ReportController {

    // Solusi sementara: menampilkan pesan info tanpa library JasperReports
    public void cetakLaporanRekapSkorPreview(int idSiswa) {
        JOptionPane.showMessageDialog(null, 
            "Fitur Laporan JasperReports sedang dinonaktifkan sementara.\n" +
            "Gunakan fitur ini setelah library JasperReports dipasang.", 
            "Info Laporan", JOptionPane.INFORMATION_MESSAGE);
    }

    public boolean eksporLaporanKePDF(String pathSimpanPDF, int idSiswa) {
        JOptionPane.showMessageDialog(null, 
            "Fitur Ekspor PDF dinonaktifkan sementara.", 
            "Info Laporan", JOptionPane.INFORMATION_MESSAGE);
        return false;
    }
}