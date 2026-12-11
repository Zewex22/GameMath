package com.mathkids.app.model;

public class Soal {
    private int idSoal;
    private String kategori; // "Penjumlahan" atau "Pengurangan"
    private String teksSoal;
    private String gambarSoal;
    private String kunciJawaban;
    private String jenisVisual; // "Buah", "Hewan", "Ular"

    public Soal() {}

    public Soal(int idSoal, String kategori, String teksSoal, String gambarSoal, String kunciJawaban, String jenisVisual) {
        this.idSoal = idSoal;
        this.kategori = kategori;
        this.teksSoal = teksSoal;
        this.gambarSoal = gambarSoal;
        this.kunciJawaban = kunciJawaban;
        this.jenisVisual = jenisVisual;
    }

    public int getIdSoal() { return idSoal; }
    public void setIdSoal(int idSoal) { this.idSoal = idSoal; }

    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    public String getTeksSoal() { return teksSoal; }
    public void setTeksSoal(String teksSoal) { this.teksSoal = teksSoal; }

    public String getGambarSoal() { return gambarSoal; }
    public void setGambarSoal(String gambarSoal) { this.gambarSoal = gambarSoal; }

    public String getKunciJawaban() { return kunciJawaban; }
    public void setKunciJawaban(String kunciJawaban) { this.kunciJawaban = kunciJawaban; }

    public String getJenisVisual() { return jenisVisual; }
    public void setJenisVisual(String jenisVisual) { this.jenisVisual = jenisVisual; }
}