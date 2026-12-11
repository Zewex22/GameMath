package com.mathkids.app.dao;

import com.mathkids.app.config.DatabaseConnection;
import com.mathkids.app.model.Soal;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SoalDAO {

    // 1. TAMBAH SOAL (CREATE)
    public boolean tambahSoal(Soal soal) {
        String query = "INSERT INTO materi_soal (kategori, teks_soal, gambar_soal, kunci_jawaban, jenis_visual) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, soal.getKategori());
            ps.setString(2, soal.getTeksSoal());
            ps.setString(3, soal.getGambarSoal());
            ps.setString(4, soal.getKunciJawaban());
            ps.setString(5, soal.getJenisVisual());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 2. AMBIL SOAL BERDASARKAN JENIS VISUAL (READ BY VISUAL)
    public List<Soal> getSoalByJenisVisual(String jenisVisual) {
        List<Soal> listSoal = new ArrayList<>();
        String query = "SELECT * FROM materi_soal WHERE jenis_visual = ? ORDER BY RAND()";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, jenisVisual);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Soal s = new Soal(
                    rs.getInt("id_soal"),
                    rs.getString("kategori"),
                    rs.getString("teks_soal"),
                    rs.getString("gambar_soal"),
                    rs.getString("kunci_jawaban"),
                    rs.getString("jenis_visual")
                );
                listSoal.add(s);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listSoal;
    }

    // 3. UBAH DATA SOAL (UPDATE)
    public boolean ubahSoal(Soal soal) {
        String query = "UPDATE materi_soal SET kategori = ?, teks_soal = ?, gambar_soal = ?, kunci_jawaban = ?, jenis_visual = ? WHERE id_soal = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, soal.getKategori());
            ps.setString(2, soal.getTeksSoal());
            ps.setString(3, soal.getGambarSoal());
            ps.setString(4, soal.getKunciJawaban());
            ps.setString(5, soal.getJenisVisual());
            ps.setInt(6, soal.getIdSoal());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 4. HAPUS SOAL (DELETE)
    public boolean hapusSoal(int idSoal) {
        String query = "DELETE FROM materi_soal WHERE id_soal = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, idSoal);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}