
package com.sewa.model;

public abstract class Pengguna {

    private String id;
    private String nama;
    private String kontak;

    protected Pengguna(String id, String nama, String kontak) {
        this.id = id;
        this.nama = nama;
        this.kontak = kontak;
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }
}
