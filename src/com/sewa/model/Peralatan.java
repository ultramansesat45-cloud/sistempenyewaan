package com.sewa.model;

public abstract class Peralatan {

    private String kode;
    private String nama;
    private double tarifHarian;
    private boolean tersedia;
    private boolean sudahDiperiksa;

    protected Peralatan(String kode, String nama, double tarifHarian) {
        this.kode = kode;
        this.nama = nama;
        this.tarifHarian = tarifHarian;
        this.tersedia = true;
        this.sudahDiperiksa = false;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public double getTarifHarian() {
        return tarifHarian;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public boolean isSudahDiperiksa() {
        return sudahDiperiksa;
    }

    void tandaiDisewa() {
        tersedia = false;
        sudahDiperiksa = false;
    }

    void tandaiKembali() {
        tersedia = true;
    }

    protected void tandaiSudahDiperiksa() {
        sudahDiperiksa = true;
    }

    public abstract double hitungBiayaSewa(long hari);

    public abstract boolean isLayakSewa();
}
