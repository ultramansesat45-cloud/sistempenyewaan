
package com.sewa.model;

public class DendaProgresif implements StrategiDenda {

    private double persentaseAwal;
    private double kenaikan;

    public DendaProgresif(
            double persentaseAwal,
            double kenaikan) {

        if (Double.isNaN(persentaseAwal)
                || Double.isInfinite(persentaseAwal)
                || Double.isNaN(kenaikan)
                || Double.isInfinite(kenaikan)
                || persentaseAwal < 0
                || persentaseAwal > 1
                || kenaikan < 0
                || kenaikan > 1) {
            throw new IllegalArgumentException(
                "Persentase harus antara 0 dan 1"
            );
        }

        this.persentaseAwal = persentaseAwal;
        this.kenaikan = kenaikan;
    }

    @Override
    public double hitungDenda(
            long hariTerlambat,
            double tarifHarian) {

        if (hariTerlambat < 0
                || Double.isNaN(tarifHarian)
                || Double.isInfinite(tarifHarian)
                || tarifHarian < 0) {
            throw new IllegalArgumentException(
                "Data perhitungan denda tidak valid"
            );
        }

        double jumlahHari = (double) hariTerlambat;

        double totalPersentase =
                (jumlahHari * persentaseAwal)
                + (kenaikan * jumlahHari
                * (jumlahHari - 1) / 2);

        return tarifHarian * totalPersentase;
    }
}
