package com.mathkids.app.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    private static final String SQLITE_URL = "jdbc:sqlite:db_mathkids_local.db";

    public static Connection getConnection() throws SQLException {
        try {
            Connection conn = DriverManager.getConnection(SQLITE_URL);
            inisialisasiDatabaseLokal(conn);
            return conn;
        } catch (SQLException e) {
            throw new SQLException("Gagal terhubung ke database SQLite: " + e.getMessage());
        }
    }

    private static void inisialisasiDatabaseLokal(Connection conn) {
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS pengguna ("
                    + "id_pengguna INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "username TEXT UNIQUE NOT NULL, "
                    + "password_hash TEXT NOT NULL, "
                    + "nama_lengkap TEXT NOT NULL, "
                    + "peran TEXT NOT NULL)");

            stmt.execute("CREATE TABLE IF NOT EXISTS siswa ("
                    + "id_siswa INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "nis TEXT UNIQUE NOT NULL, "
                    + "nama_siswa TEXT NOT NULL, "
                    + "kelas TEXT NOT NULL, "
                    + "id_pengguna_ortu INTEGER)");

            stmt.execute("CREATE TABLE IF NOT EXISTS materi_soal ("
                    + "id_soal INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "kategori TEXT NOT NULL, "
                    + "teks_soal TEXT NOT NULL, "
                    + "gambar_soal TEXT, "
                    + "kunci_jawaban TEXT NOT NULL, "
                    + "jenis_visual TEXT NOT NULL)");

            stmt.execute("CREATE TABLE IF NOT EXISTS sesi_game ("
                    + "id_sesi INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "id_siswa INTEGER NOT NULL, "
                    + "mode_game TEXT NOT NULL, "
                    + "waktu_mulai TEXT NOT NULL, "
                    + "waktu_selesai TEXT NOT NULL, "
                    + "total_skor INTEGER NOT NULL, "
                    + "id_guru_operator INTEGER NOT NULL, "
                    + "is_synced INTEGER DEFAULT 0)");

            stmt.execute("CREATE TABLE IF NOT EXISTS detail_jawaban ("
                    + "id_detail INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "id_sesi INTEGER NOT NULL, "
                    + "id_soal INTEGER NOT NULL, "
                    + "jawaban_siswa TEXT NOT NULL, "
                    + "status_benar INTEGER NOT NULL, "
                    + "durasi_jawab_detik INTEGER NOT NULL)");

            // Pakai INSERT OR REPLACE biar akun admin pasti ter-update
            stmt.execute("INSERT OR REPLACE INTO pengguna (id_pengguna, username, password_hash, nama_lengkap, peran) "
        + "VALUES (1, 'admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'Guru Operator', 'Guru')");

        } catch (SQLException e) {
            System.err.println("Gagal inisialisasi tabel SQLite: " + e.getMessage());
        }
    }
}