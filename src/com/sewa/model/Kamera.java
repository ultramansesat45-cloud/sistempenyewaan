
package com.sewa.model;

public class Kamera extends Peralatan implements BerbasisBaterai {

    private static final int BATAS_BATERAI_MINIMUM = 50;
    private static final int LEVEL_BATERAI_PENUH = 100;

    private int levelBaterai;
    private boolean sensorBaik;

    public Kamera(String kode, String nama, double tarifHarian,
                  int levelBaterai, boolean sensorBaik) {
        super(kode, nama, tarifHarian);

        if (levelBaterai < 0 || levelBaterai > 100) {
            throw new IllegalArgumentException(
                "Level baterai harus antara 0 sampai 100"
            );
        }

        this.levelBaterai = levelBaterai;
        this.sensorBaik = sensorBaik;
    }

    public void catatPemeriksaan(int levelTerbaca, boolean sensorBaik) {
        if (levelTerbaca < 0 || levelTerbaca > 100) {
            throw new IllegalArgumentException(
                "Level baterai harus antara 0 sampai 100"
            );
        }

        this.levelBaterai = levelTerbaca;
        this.sensorBaik = sensorBaik;
        tandaiSudahDiperiksa();
    }

    @Override
    public boolean isBateraiCukup() {
        return levelBaterai >= BATAS_BATERAI_MINIMUM;
    }

    @Override
    public void isiBaterai() {
        levelBaterai = LEVEL_BATERAI_PENUH;
    }

    @Override
    public boolean isLayakSewa() {
        return isSudahDiperiksa()
                && sensorBaik
                && isBateraiCukup();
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
