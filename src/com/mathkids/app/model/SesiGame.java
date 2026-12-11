package com.mathkids.app.model;

import java.sql.Timestamp;

public class SesiGame {
    private int idSesi;
    private int idSiswa;
    private String modeGame;
    private Timestamp waktuMulai;
    private Timestamp waktuSelesai;
    private int totalSkor;
    private int idGuruOperator;

    public SesiGame() {}

    public SesiGame(int idSesi, int idSiswa, String modeGame, Timestamp waktuMulai, Timestamp waktuSelesai, int totalSkor, int idGuruOperator) {
        this.idSesi = idSesi;
        this.idSiswa = idSiswa;
        this.modeGame = modeGame;
        this.waktuMulai = waktuMulai;
        this.waktuSelesai = waktuSelesai;
        this.totalSkor = totalSkor;
        this.idGuruOperator = idGuruOperator;
    }

    public int getIdSesi() { return idSesi; }
    public void setIdSesi(int idSesi) { this.idSesi = idSesi; }

    public int getIdSiswa() { return idSiswa; }
    public void setIdSiswa(int idSiswa) { this.idSiswa = idSiswa; }

    public String getModeGame() { return modeGame; }
    public void setModeGame(String modeGame) { this.modeGame = modeGame; }

    public Timestamp getWaktuMulai() { return waktuMulai; }
    public void setWaktuMulai(Timestamp waktuMulai) { this.waktuMulai = waktuMulai; }

    public Timestamp getWaktuSelesai() { return waktuSelesai; }
    public void setWaktuSelesai(Timestamp waktuSelesai) { this.waktuSelesai = waktuSelesai; }

    public int getTotalSkor() { return totalSkor; }
    public void setTotalSkor(int totalSkor) { this.totalSkor = totalSkor; }

    public int getIdGuruOperator() { return idGuruOperator; }
    public void setIdGuruOperator(int idGuruOperator) { this.idGuruOperator = idGuruOperator; }
}