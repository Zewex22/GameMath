package com.mathkids.app.model;

public class DetailJawaban {
    private int idDetail;
    private int idSesi;
    private int idSoal;
    private String jawabanSiswa;
    private boolean statusBenar;
    private int durasiJawabDetik;

    public DetailJawaban() {}

    public DetailJawaban(int idDetail, int idSesi, int idSoal, String jawabanSiswa, boolean statusBenar, int durasiJawabDetik) {
        this.idDetail = idDetail;
        this.idSesi = idSesi;
        this.idSoal = idSoal;
        this.jawabanSiswa = jawabanSiswa;
        this.statusBenar = statusBenar;
        this.durasiJawabDetik = durasiJawabDetik;
    }

    public int getIdDetail() { return idDetail; }
    public void setIdDetail(int idDetail) { this.idDetail = idDetail; }

    public int getIdSesi() { return idSesi; }
    public void setIdSesi(int idSesi) { this.idSesi = idSesi; }

    public int getIdSoal() { return idSoal; }
    public void setIdSoal(int idSoal) { this.idSoal = idSoal; }

    public String getJawabanSiswa() { return jawabanSiswa; }
    public void setJawabanSiswa(String jawabanSiswa) { this.jawabanSiswa = jawabanSiswa; }

    public boolean isStatusBenar() { return statusBenar; }
    public void setStatusBenar(boolean statusBenar) { this.statusBenar = statusBenar; }

    public int getDurasiJawabDetik() { return durasiJawabDetik; }
    public void setDurasiJawabDetik(int durasiJawabDetik) { this.durasiJawabDetik = durasiJawabDetik; }
}