package com.mathkids.app.dao;

import com.mathkids.app.config.DatabaseConnection;
import com.mathkids.app.model.Siswa;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SiswaDAO {

    // 1. TAMBAH SISWA (CREATE)
    public boolean tambahSiswa(Siswa siswa) {
        String query = "INSERT INTO siswa (nis, nama_siswa, kelas, id_pengguna_ortu) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setString(1, siswa.getNis());
            ps.setString(2, siswa.getNamaSiswa());
            ps.setString(3, siswa.getKelas());
            if (siswa.getIdPenggunaOrtu() > 0) {
                ps.setInt(4, siswa.getIdPenggunaOrtu());
            } else {
                ps.setNull(4, Types.INTEGER);
            }
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 2. AMBIL SEMUA SISWA (READ ALL)
    public List<Siswa> getAllSiswa() {
        List<Siswa> listSiswa = new ArrayList<>();
        String query = "SELECT * FROM siswa ORDER BY nama_siswa ASC";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                Siswa s = new Siswa(
                    rs.getInt("id_siswa"),
                    rs.getString("nis"),
                    rs.getString("nama_siswa"),
                    rs.getString("kelas"),
                    rs.getInt("id_pengguna_ortu")
                );
                listSiswa.add(s);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listSiswa;
    }

    // 3. UBAH DATA SISWA (UPDATE)
    public boolean ubahSiswa(Siswa siswa) {
        String query = "UPDATE siswa SET nis = ?, nama_siswa = ?, kelas = ?, id_pengguna_ortu = ? WHERE id_siswa = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, siswa.getNis());
            ps.setString(2, siswa.getNamaSiswa());
            ps.setString(3, siswa.getKelas());
            if (siswa.getIdPenggunaOrtu() > 0) {
                ps.setInt(4, siswa.getIdPenggunaOrtu());
            } else {
                ps.setNull(4, Types.INTEGER);
            }
            ps.setInt(5, siswa.getIdSiswa());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 4. HAPUS SISWA (DELETE)
    public boolean hapusSiswa(int idSiswa) {
        String query = "DELETE FROM siswa WHERE id_siswa = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, idSiswa);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}