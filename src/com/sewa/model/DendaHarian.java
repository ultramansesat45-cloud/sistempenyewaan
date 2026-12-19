
package com.sewa.model;

public class DendaHarian implements StrategiDenda {

    private double persentase;

    public DendaHarian(double persentase) {
        if (Double.isNaN(persentase)
                || Double.isInfinite(persentase)
                || persentase < 0
                || persentase > 1) {
            throw new IllegalArgumentException(
                "Persentase harus antara 0 dan 1"
            );
        }

        this.persentase = persentase;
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

        return hariTerlambat * tarifHarian * persentase;
    }
}
