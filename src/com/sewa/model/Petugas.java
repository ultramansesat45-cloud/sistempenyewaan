
package com.sewa.model;

public class Petugas extends Pengguna {

    private String nomorPegawai;

    public Petugas(String id, String nama, String kontak,
                   String nomorPegawai) {
        super(id, nama, kontak);
        this.nomorPegawai = nomorPegawai;
    }

    public void periksaKamera(Kamera kamera,
                              int levelTerbaca,
                              boolean sensorBaik) {

        if (kamera == null) {
            throw new IllegalArgumentException(
                "Kamera tidak boleh kosong"
            );
        }

        kamera.catatPemeriksaan(levelTerbaca, sensorBaik);

        // Mengisi baterai otomatis jika kurang dari 50%
        if (!kamera.isBateraiCukup()) {
            kamera.isiBaterai();
        }
    }

    public void periksaLensa(Lensa lensa,
                             boolean bebasJamur,
                             boolean bebasGores) {

        if (lensa == null) {
            throw new IllegalArgumentException(
                "Lensa tidak boleh kosong"
            );
        }

        lensa.catatPemeriksaan(bebasJamur, bebasGores);
    }
}
