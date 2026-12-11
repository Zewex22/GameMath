package com.mathkids.app.controller;

import com.mathkids.app.dao.SesiGameDAO;
import com.mathkids.app.dao.SoalDAO;
import com.mathkids.app.model.DetailJawaban;
import com.mathkids.app.model.SesiGame;
import com.mathkids.app.model.Soal;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class GameController {
    private final SoalDAO soalDAO = new SoalDAO();
    private final SesiGameDAO sesiDAO = new SesiGameDAO();

    private List<Soal> daftarSoal;
    private List<DetailJawaban> daftarDetailJawaban;
    private int indeksSoalSekarang = 0;
    private int totalSkor = 0;
    private Timestamp waktuMulai;

    // Memulai sesi permainan baru berdasarkan jenis visual (Buah/Hewan/Ular)
    public void mulaiSesiGame(String jenisVisual) {
        this.daftarSoal = soalDAO.getSoalByJenisVisual(jenisVisual);
        this.daftarDetailJawaban = new ArrayList<>();
        this.indeksSoalSekarang = 0;
        this.totalSkor = 0;
        this.waktuMulai = new Timestamp(System.currentTimeMillis());
    }

    public Soal getSoalSekarang() {
        if (daftarSoal != null && indeksSoalSekarang < daftarSoal.size()) {
            return daftarSoal.get(indeksSoalSekarang);
        }
        return null;
    }

    // Memproses jawaban siswa per soal
    public boolean jawabSoal(String jawabanSiswa, int durasiJawabDetik) {
        Soal soal = getSoalSekarang();
        if (soal == null) return false;

        boolean statusBenar = soal.getKunciJawaban().trim().equalsIgnoreCase(jawabanSiswa.trim());
        if (statusBenar) {
            totalSkor += 10;
        }

        DetailJawaban detail = new DetailJawaban();
        detail.setIdSoal(soal.getIdSoal());
        detail.setJawabanSiswa(jawabanSiswa);
        detail.setStatusBenar(statusBenar);
        detail.setDurasiJawabDetik(durasiJawabDetik);
        daftarDetailJawaban.add(detail);

        indeksSoalSekarang++;
        return statusBenar;
    }

    // Menyimpan transaksi master-detail ketika game selesai
    public boolean selesaikanDanSimpanSesi(int idSiswa, String modeGame, int idGuru) {
        SesiGame sesi = new SesiGame();
        sesi.setIdSiswa(idSiswa);
        sesi.setModeGame(modeGame);
        sesi.setWaktuMulai(waktuMulai);
        sesi.setWaktuSelesai(new Timestamp(System.currentTimeMillis()));
        sesi.setTotalSkor(totalSkor);
        sesi.setIdGuruOperator(idGuru);

        return sesiDAO.simpanTransaksiSesiGame(sesi, daftarDetailJawaban);
    }

    public int getTotalSkor() { return totalSkor; }
    public boolean isGameSelesai() { return daftarSoal == null || indeksSoalSekarang >= daftarSoal.size(); }
}