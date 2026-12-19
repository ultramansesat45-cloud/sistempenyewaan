
package com.sewa.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class TransaksiSewa {

    private Pelanggan pelanggan;
    private Peralatan peralatan;
    private StrategiDenda strategi;

    private LocalDate tanggalSewa;
    private LocalDate jatuhTempo;
    private LocalDate tanggalKembali;

    private double biayaSewa;
    private double denda;

    // Package-private constructor
    TransaksiSewa(Pelanggan pelanggan,
                  Peralatan peralatan,
                  StrategiDenda strategi,
                  LocalDate tanggalSewa,
                  long hari) {

        if (pelanggan == null || peralatan == null
                || strategi == null || tanggalSewa == null
                || hari <= 0) {
            throw new IllegalArgumentException();
        }

        this.pelanggan = pelanggan;
        this.peralatan = peralatan;
        this.strategi = strategi;
        this.tanggalSewa = tanggalSewa;
        this.jatuhTempo = tanggalSewa.plusDays(hari);

        // Biaya dikunci saat transaksi dibuat
        this.biayaSewa = peralatan.hitungBiayaSewa(hari);
        this.denda = 0;
    }

    public void selesaikan(LocalDate tanggalKembali)
            throws PengembalianTidakValidException {

        if (tanggalKembali == null) {
            throw new IllegalArgumentException();
        }

        if (this.tanggalKembali != null) {
            throw new PengembalianTidakValidException(
                    "Transaksi sudah selesai"
            );
        }

        if (tanggalKembali.isBefore(tanggalSewa)) {
            throw new PengembalianTidakValidException(
                    "Tanggal pengembalian tidak valid"
            );
        }

        long hariTerlambat = 0;

        if (tanggalKembali.isAfter(jatuhTempo)) {
            hariTerlambat = ChronoUnit.DAYS.between(
                    jatuhTempo, tanggalKembali
            );
        }

        // Hitung dahulu sebelum mengubah data transaksi
        double dendaLokal = 0;

        if (hariTerlambat > 0) {
            dendaLokal = strategi.hitungDenda(
                    hariTerlambat,
                    peralatan.getTarifHarian()
            );
        }

        // Simpan bersama setelah perhitungan berhasil
        this.tanggalKembali = tanggalKembali;
        this.denda = dendaLokal;
    }

    public double hitungTotal() {
        return biayaSewa + denda;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public Peralatan getPeralatan() {
        return peralatan;
    }

    public LocalDate getTanggalSewa() {
        return tanggalSewa;
    }

    public LocalDate getJatuhTempo() {
        return jatuhTempo;
    }

    public LocalDate getTanggalKembali() {
        return tanggalKembali;
    }

    public double getBiayaSewa() {
        return biayaSewa;
    }

    public double getDenda() {
        return denda;
    }
}
