package com.mathkids.app.dao;

import com.mathkids.app.config.DatabaseConnection;
import com.mathkids.app.model.DetailJawaban;
import com.mathkids.app.model.SesiGame;

import java.sql.*;
import java.util.List;

public class SesiGameDAO {

    public boolean simpanTransaksiSesiGame(SesiGame sesi, List<DetailJawaban> detailList) {
        Connection conn = null;
        PreparedStatement psMaster = null;
        PreparedStatement psDetail = null;
        ResultSet rsMaster = null;

        String queryMaster = "INSERT INTO sesi_game (id_siswa, mode_game, waktu_mulai, waktu_selesai, total_skor, id_guru_operator) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        
        String queryDetail = "INSERT INTO detail_jawaban (id_sesi, id_soal, jawaban_siswa, status_benar, durasi_jawab_detik) "
                + "VALUES (?, ?, ?, ?, ?)";

        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);

            psMaster = conn.prepareStatement(queryMaster, Statement.RETURN_GENERATED_KEYS);
            psMaster.setInt(1, sesi.getIdSiswa());
            psMaster.setString(2, sesi.getModeGame());
            psMaster.setTimestamp(3, sesi.getWaktuMulai());
            psMaster.setTimestamp(4, sesi.getWaktuSelesai());
            psMaster.setInt(5, sesi.getTotalSkor());
            psMaster.setInt(6, sesi.getIdGuruOperator());
            
            psMaster.executeUpdate();

            rsMaster = psMaster.getGeneratedKeys();
            int generatedIdSesi = 0;
            if (rsMaster.next()) {
                generatedIdSesi = rsMaster.getInt(1);
            } else {
                throw new SQLException("Gagal mendapatkan ID Sesi Game.");
            }

            psDetail = conn.prepareStatement(queryDetail);
            for (DetailJawaban detail : detailList) {
                psDetail.setInt(1, generatedIdSesi);
                psDetail.setInt(2, detail.getIdSoal());
                psDetail.setString(3, detail.getJawabanSiswa());
                psDetail.setBoolean(4, detail.isStatusBenar());
                psDetail.setInt(5, detail.getDurasiJawabDetik());
                psDetail.addBatch();
            }
            psDetail.executeBatch();

            conn.commit();
            return true;

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (rsMaster != null) rsMaster.close();
                if (psMaster != null) psMaster.close();
                if (psDetail != null) psDetail.close();
                if (conn != null) conn.setAutoCommit(true);
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
}