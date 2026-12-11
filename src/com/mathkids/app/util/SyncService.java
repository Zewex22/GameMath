package com.mathkids.app.service;

import com.mathkids.app.util.NetworkChecker;
import java.sql.*;

public class SyncService {

    public static void sinkronkanDataOfflineKeOnline() {
        if (!NetworkChecker.isOnline()) return;

        String querySelectLocal = "SELECT * FROM sesi_game WHERE is_synced = 0";
        
        try (Connection localConn = DriverManager.getConnection("jdbc:sqlite:db_mathkids_local.db");
             Statement st = localConn.createStatement();
             ResultSet rs = st.executeQuery(querySelectLocal);
             Connection onlineConn = DriverManager.getConnection("jdbc:mysql://IP_SERVER_KAMU:3306/db_mathkids", "root", "")) {

            String queryInsertOnline = "INSERT INTO sesi_game (id_siswa, mode_game, waktu_mulai, waktu_selesai, total_skor, id_guru_operator) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement psOnline = onlineConn.prepareStatement(queryInsertOnline);

            while (rs.next()) {
                psOnline.setInt(1, rs.getInt("id_siswa"));
                psOnline.setString(2, rs.getString("mode_game"));
                psOnline.setString(3, rs.getString("waktu_mulai"));
                psOnline.setString(4, rs.getString("waktu_selesai"));
                psOnline.setInt(5, rs.getInt("total_skor"));
                psOnline.setInt(6, rs.getInt("id_guru_operator"));
                psOnline.executeUpdate();

                // Tandai data lokal sudah terkirim
                Statement stUpdate = localConn.createStatement();
                stUpdate.executeUpdate("UPDATE sesi_game SET is_synced = 1 WHERE id_sesi = " + rs.getInt("id_sesi"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}