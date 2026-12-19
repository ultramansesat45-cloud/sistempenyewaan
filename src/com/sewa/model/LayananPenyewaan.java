
package com.sewa.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LayananPenyewaan {

    private List<Peralatan> daftarPeralatan;
    private List<TransaksiSewa> daftarTransaksi;

    public LayananPenyewaan(List<Peralatan> daftarPeralatan) {
        if (daftarPeralatan == null) {
            throw new IllegalArgumentException();
        }

        for (Peralatan alat : daftarPeralatan) {
            if (alat == null) {
                throw new IllegalArgumentException();
            }
        }

        // Membuat salinan defensif
        this.daftarPeralatan = new ArrayList<>(daftarPeralatan);
        this.daftarTransaksi = new ArrayList<>();
    }

    public boolean cekKetersediaan(Peralatan alat) {
        if (alat == null) {
            throw new IllegalArgumentException();
        }

        return alat.isTersedia() && alat.isLayakSewa();
    }

    public TransaksiSewa sewa(
            Pelanggan pelanggan,
            Peralatan alat,
            long hari,
            LocalDate tanggalSewa,
            StrategiDenda strategi)
            throws AlatTidakTersediaException {

        if (pelanggan == null || alat == null
                || tanggalSewa == null || strategi == null
                || hari <= 0) {
            throw new IllegalArgumentException();
        }

        if (!daftarPeralatan.contains(alat)) {
            throw new IllegalArgumentException();
        }

        if (!cekKetersediaan(alat)) {
            throw new AlatTidakTersediaException(
                    "Peralatan tidak tersedia atau tidak layak disewa"
            );
        }

        TransaksiSewa transaksi = new TransaksiSewa(
                pelanggan, alat, strategi, tanggalSewa, hari
        );

        alat.tandaiDisewa();
        daftarTransaksi.add(transaksi);

        return transaksi;
    }

    public double kembalikan(
            TransaksiSewa transaksi,
            LocalDate tanggalKembali)
            throws PengembalianTidakValidException {

        if (transaksi == null || tanggalKembali == null) {
            throw new IllegalArgumentException();
        }

        if (!daftarTransaksi.contains(transaksi)) {
            throw new PengembalianTidakValidException(
                    "Transaksi tidak terdaftar"
            );
        }

        if (transaksi.getTanggalKembali() != null) {
            throw new PengembalianTidakValidException(
                    "Transaksi sudah selesai"
            );
        }

        Peralatan alat = transaksi.getPeralatan();

        if (!alat.isSudahDiperiksa()) {
            throw new PengembalianTidakValidException(
                    "Peralatan belum diperiksa"
            );
        }

        transaksi.selesaikan(tanggalKembali);

        alat.tandaiKembali();

        return transaksi.hitungTotal();
    }
}
