package com.mathkids.app.model;

public class Siswa {
    private int idSiswa;
    private String nis;
    private String namaSiswa;
    private String kelas;
    private int idPenggunaOrtu;

    public Siswa() {}

    public Siswa(int idSiswa, String nis, String namaSiswa, String kelas, int idPenggunaOrtu) {
        this.idSiswa = idSiswa;
        this.nis = nis;
        this.namaSiswa = namaSiswa;
        this.kelas = kelas;
        this.idPenggunaOrtu = idPenggunaOrtu;
    }

    public int getIdSiswa() { return idSiswa; }
    public void setIdSiswa(int idSiswa) { this.idSiswa = idSiswa; }

    public String getNis() { return nis; }
    public void setNis(String nis) { this.nis = nis; }

    public String getNamaSiswa() { return namaSiswa; }
    public void setNamaSiswa(String namaSiswa) { this.namaSiswa = namaSiswa; }

    public String getKelas() { return kelas; }
    public void setKelas(String kelas) { this.kelas = kelas; }

    public int getIdPenggunaOrtu() { return idPenggunaOrtu; }
    public void setIdPenggunaOrtu(int idPenggunaOrtu) { this.idPenggunaOrtu = idPenggunaOrtu; }
}