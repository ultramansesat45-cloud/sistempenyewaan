
package com.sewa.model;

public class Lensa extends Peralatan {

    private boolean bebasJamur;
    private boolean bebasGores;

    public Lensa(String kode, String nama, double tarifHarian,
                 boolean bebasJamur, boolean bebasGores) {
        super(kode, nama, tarifHarian);
        this.bebasJamur = bebasJamur;
        this.bebasGores = bebasGores;
    }

    public void catatPemeriksaan(boolean bebasJamur, boolean bebasGores) {
        this.bebasJamur = bebasJamur;
        this.bebasGores = bebasGores;
        tandaiSudahDiperiksa();
    }

    @Override
    public boolean isLayakSewa() {
        return isSudahDiperiksa()
                && bebasJamur
                && bebasGores;
    }

    @Override
    public double hitungBiayaSewa(long hari) {
        if (hari <= 0) {
            throw new IllegalArgumentException(
                "Lama sewa tidak valid"
            );
        }

        return getTarifHarian() * hari;
    }
}
