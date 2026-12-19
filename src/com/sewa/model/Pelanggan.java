
package com.sewa.model;

public class Pelanggan extends Pengguna {

    private String nomorIdentitas;

    public Pelanggan(String id, String nama, String kontak,
                     String nomorIdentitas) {
        super(id, nama, kontak);
        this.nomorIdentitas = nomorIdentitas;
    }

    public boolean verifikasiIdentitas(String masukan) {
        return nomorIdentitas != null
                && nomorIdentitas.equals(masukan);
    }
}
