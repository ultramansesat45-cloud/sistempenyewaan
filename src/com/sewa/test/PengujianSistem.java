
package com.sewa.test;

import com.sewa.model.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PengujianSistem {

    public static void main(String[] args) {

        System.out.println("=== PENGUJIAN SISTEM PENYEWAAN ===");

        Kamera kamera = new Kamera(
            "K001", "Kamera DSLR", 150000, 80, true
        );

        Lensa lensa = new Lensa(
            "L001", "Lensa 50mm", 75000, true, true
        );

        Pelanggan pelanggan = new Pelanggan(
            "P001", "Pelanggan A", "08123456789", "ID001"
        );

        Petugas petugas = new Petugas(
            "PT001", "Petugas A", "08123456780", "PG001"
        );

        // Pengujian verifikasi identitas
        System.out.println("\n=== VERIFIKASI IDENTITAS ===");

        System.out.println(
            "Verifikasi identitas: "
            + pelanggan.verifikasiIdentitas("ID001")
        );

        // Pengujian pemeriksaan peralatan
        petugas.periksaKamera(kamera, 80, true);
        petugas.periksaLensa(lensa, true, true);

        System.out.println("\n=== KELAYAKAN PERALATAN ===");

        System.out.println(
            "Kamera layak sewa: " + kamera.isLayakSewa()
        );

        System.out.println(
            "Lensa layak sewa: " + lensa.isLayakSewa()
        );

        // Pengujian polymorphism
        System.out.println("\n=== PENGUJIAN POLYMORPHISM ===");

        Peralatan[] daftarPeralatan = {kamera, lensa};

        for (Peralatan alat : daftarPeralatan) {
            System.out.println(
                alat.getNama()
                + " - Layak sewa: "
                + alat.isLayakSewa()
            );
        }

        // Polymorphism biaya sewa
        System.out.println("\n=== POLYMORPHISM BIAYA SEWA ===");

        long lamaSewa = 3;

        for (Peralatan alat : daftarPeralatan) {
            System.out.println(
                alat.getNama()
                + " - Biaya sewa 3 hari: Rp"
                + alat.hitungBiayaSewa(lamaSewa)
            );
        }

        // Pengujian inheritance
        System.out.println("\n=== PENGUJIAN INHERITANCE ===");

        System.out.println(
            "Kamera mewarisi Peralatan: "
            + (kamera instanceof Peralatan)
        );

        System.out.println(
            "Lensa mewarisi Peralatan: "
            + (lensa instanceof Peralatan)
        );

        System.out.println(
            "Pelanggan mewarisi Pengguna: "
            + (pelanggan instanceof Pengguna)
        );

        System.out.println(
            "Petugas mewarisi Pengguna: "
            + (petugas instanceof Pengguna)
        );

        // Pengujian interface
        System.out.println("\n=== PENGUJIAN INTERFACE ===");

        BerbasisBaterai perangkat = kamera;

        System.out.println(
            "Kamera menggunakan interface BerbasisBaterai: "
            + perangkat.isBateraiCukup()
        );

        // Pengujian Strategy Pattern
        System.out.println("\n=== PENGUJIAN STRATEGY PATTERN ===");

        StrategiDenda strategi1 = new DendaHarian(0);
        StrategiDenda strategi2 = new DendaProgresif(0, 0);

        System.out.println(
            "DendaHarian menggunakan StrategiDenda: "
            + (strategi1 instanceof StrategiDenda)
        );

        System.out.println(
            "DendaProgresif menggunakan StrategiDenda: "
            + (strategi2 instanceof StrategiDenda)
        );

        // Pengujian polymorphism perhitungan denda
        System.out.println("\n=== POLYMORPHISM PERHITUNGAN DENDA ===");

        StrategiDenda dendaHarian = new DendaHarian(0.10);
        StrategiDenda dendaProgresif =
            new DendaProgresif(0.10, 0.05);

        double hasilDendaHarian =
            dendaHarian.hitungDenda(3, 150000);

        double hasilDendaProgresif =
            dendaProgresif.hitungDenda(3, 150000);

        System.out.println(
            "Denda harian 3 hari: Rp" + hasilDendaHarian
        );

        System.out.println(
            "Denda progresif 3 hari: Rp" + hasilDendaProgresif
        );

        // Pengujian baterai
        System.out.println("\n=== PENGUJIAN BATERAI ===");

        Kamera kameraBateraiRendah = new Kamera(
            "K002", "Kamera Baterai Rendah",
            150000, 30, true
        );

        petugas.periksaKamera(kameraBateraiRendah, 30, true);

        System.out.println(
            "Baterai cukup setelah pemeriksaan: "
            + kameraBateraiRendah.isBateraiCukup()
        );

        System.out.println(
            "Kamera layak sewa setelah pemeriksaan: "
            + kameraBateraiRendah.isLayakSewa()
        );

        // Pengujian validasi baterai
        System.out.println("\n=== PENGUJIAN VALIDASI ===");

        try {
            petugas.periksaKamera(kamera, 120, true);
            System.out.println("Validasi gagal");
        } catch (IllegalArgumentException e) {
            System.out.println("Baterai di luar rentang ditolak: true");
        }

        // Pengujian transaksi penyewaan dan pengembalian
        System.out.println("\n=== PENGUJIAN TRANSAKSI ===");

        List<Peralatan> daftar = new ArrayList<>();
        daftar.add(kamera);
        daftar.add(lensa);

        LayananPenyewaan layanan = new LayananPenyewaan(daftar);

        System.out.println(
            "Kamera tersedia sebelum disewa: "
            + layanan.cekKetersediaan(kamera)
        );

        try {
            LocalDate tanggalSewa = LocalDate.of(2026, 12, 5);

            // Strategi belum menghitung denda karena pengembalian tepat waktu
            StrategiDenda strategi = new DendaHarian(0);

            TransaksiSewa transaksi = layanan.sewa(
                pelanggan,
                kamera,
                3,
                tanggalSewa,
                strategi
            );

            System.out.println(
                "Transaksi berhasil dibuat: " + (transaksi != null)
            );

            System.out.println(
                "Biaya sewa: Rp" + transaksi.getBiayaSewa()
            );

            System.out.println(
                "Kamera tersedia setelah disewa: "
                + kamera.isTersedia()
            );

            // Pemeriksaan peralatan sebelum pengembalian
            petugas.periksaKamera(kamera, 80, true);

            // Pengembalian tepat pada tanggal jatuh tempo
            double total = layanan.kembalikan(
                transaksi,
                LocalDate.of(2026, 12, 8)
            );

            System.out.println(
                "Total pembayaran: Rp" + total
            );

            System.out.println(
                "Tanggal pengembalian: "
                + transaksi.getTanggalKembali()
            );

            System.out.println(
                "Kamera tersedia setelah dikembalikan: "
                + kamera.isTersedia()
            );

        } catch (AlatTidakTersediaException
                | PengembalianTidakValidException e) {

            System.out.println(
                "Pengujian transaksi gagal: " + e.getMessage()
            );
        }

      
        // Pengujian transaksi dengan keterlambatan
        System.out.println("\n=== PENGUJIAN DENDA KETERLAMBATAN ===");

        Kamera kameraTerlambat = new Kamera(
            "K020", "Kamera Terlambat", 150000, 80, true
        );

        petugas.periksaKamera(kameraTerlambat, 80, true);

        List<Peralatan> daftarTerlambat = new ArrayList<>();
        daftarTerlambat.add(kameraTerlambat);

        LayananPenyewaan layananTerlambat =
            new LayananPenyewaan(daftarTerlambat);

        try {
            TransaksiSewa transaksiTerlambat =
                layananTerlambat.sewa(
                    pelanggan,
                    kameraTerlambat,
                    3,
                    LocalDate.of(2026, 12, 5),
                    new DendaHarian(0.10)
                );

            petugas.periksaKamera(kameraTerlambat, 80, true);

            double totalTerlambat =
                layananTerlambat.kembalikan(
                    transaksiTerlambat,
                    LocalDate.of(2026, 12, 10)
                );

            System.out.println(
                "Lama keterlambatan: 2 hari"
            );

            System.out.println(
                "Biaya sewa: Rp" + transaksiTerlambat.getBiayaSewa()
            );

            System.out.println(
                "Denda keterlambatan: Rp"
                + transaksiTerlambat.getDenda()
            );

            System.out.println(
                "Total pembayaran: Rp" + totalTerlambat
            );

        } catch (AlatTidakTersediaException
                | PengembalianTidakValidException e) {

            System.out.println(
                "Pengujian denda gagal: " + e.getMessage()
            );
        }
  
        // Pengujian kondisi gagal
        System.out.println("\n=== PENGUJIAN KONDISI GAGAL ===");

        LocalDate tanggalTes = LocalDate.of(2026, 12, 5);
        StrategiDenda strategiTes = new DendaHarian(0);

        // 1. Menguji penyewaan kamera yang sudah disewa
        Kamera kameraTes = new Kamera(
            "K010", "Kamera Tes", 150000, 80, true
        );

        petugas.periksaKamera(kameraTes, 80, true);

        List<Peralatan> daftarTes = new ArrayList<>();
        daftarTes.add(kameraTes);

        LayananPenyewaan layananTes =
            new LayananPenyewaan(daftarTes);

        try {
            layananTes.sewa(
                pelanggan, kameraTes, 3,
                tanggalTes, strategiTes
            );

            layananTes.sewa(
                pelanggan, kameraTes, 3,
                tanggalTes, strategiTes
            );

            System.out.println(
                "Gagal: kamera yang sudah disewa diterima"
            );

        } catch (AlatTidakTersediaException e) {
            System.out.println(
                "Kamera yang sudah disewa ditolak: true"
            );
        }

        // 2. Menguji penyewaan lensa yang belum layak
        Lensa lensaTes = new Lensa(
            "L010", "Lensa Tes", 75000, false, true
        );

        List<Peralatan> daftarLensa = new ArrayList<>();
        daftarLensa.add(lensaTes);

        LayananPenyewaan layananLensa =
            new LayananPenyewaan(daftarLensa);

        try {
            layananLensa.sewa(
                pelanggan, lensaTes, 3,
                tanggalTes, strategiTes
            );

            System.out.println(
                "Gagal: lensa tidak layak diterima"
            );

        } catch (AlatTidakTersediaException e) {
            System.out.println(
                "Lensa tidak layak sewa ditolak: true"
            );
        }

        // 3. Menguji pengembalian tanpa pemeriksaan
        Kamera kameraKembali = new Kamera(
            "K011", "Kamera Pengembalian", 150000, 80, true
        );

        petugas.periksaKamera(kameraKembali, 80, true);

        List<Peralatan> daftarKembali = new ArrayList<>();
        daftarKembali.add(kameraKembali);

        LayananPenyewaan layananKembali =
            new LayananPenyewaan(daftarKembali);

        TransaksiSewa transaksiKembali = null;

        try {
            transaksiKembali = layananKembali.sewa(
                pelanggan, kameraKembali, 3,
                tanggalTes, strategiTes
            );

            layananKembali.kembalikan(
                transaksiKembali,
                tanggalTes.plusDays(3)
            );

            System.out.println(
                "Gagal: pengembalian tanpa pemeriksaan diterima"
            );

        } catch (PengembalianTidakValidException e) {
            System.out.println(
                "Pengembalian tanpa pemeriksaan ditolak: true"
            );

        } catch (AlatTidakTersediaException e) {
            System.out.println(
                "Kesalahan penyewaan kamera pengembalian"
            );
        }

        // 4. Menguji transaksi yang tidak terdaftar
        Kamera kameraAsing = new Kamera(
            "K012", "Kamera Asing", 150000, 80, true
        );

        petugas.periksaKamera(kameraAsing, 80, true);

        List<Peralatan> daftarAsing = new ArrayList<>();
        daftarAsing.add(kameraAsing);

        LayananPenyewaan layananAsing =
            new LayananPenyewaan(daftarAsing);

        // Buat transaksi melalui layanan lain
        Kamera kameraPemilik = new Kamera(
            "K013", "Kamera Pemilik", 150000, 80, true
        );

        petugas.periksaKamera(kameraPemilik, 80, true);

        List<Peralatan> daftarPemilik = new ArrayList<>();
        daftarPemilik.add(kameraPemilik);

        LayananPenyewaan layananPemilik =
            new LayananPenyewaan(daftarPemilik);

        try {
            TransaksiSewa transaksiAsing = layananPemilik.sewa(
                pelanggan, kameraPemilik, 3,
                tanggalTes, strategiTes
            );

            // Transaksi dicoba dikembalikan melalui layanan berbeda
            layananAsing.kembalikan(
                transaksiAsing,
                tanggalTes.plusDays(3)
            );

            System.out.println(
                "Gagal: transaksi tidak terdaftar diterima"
            );

        } catch (AlatTidakTersediaException e) {
            System.out.println(
                "Kesalahan saat membuat transaksi pengujian"
            );

        } catch (PengembalianTidakValidException e) {
            System.out.println(
                "Transaksi tidak terdaftar ditolak: true"
            );
        }

        // 5. Menguji pengembalian transaksi yang sudah selesai
        Kamera kameraSelesai = new Kamera(
            "K014", "Kamera Selesai", 150000, 80, true
        );

        petugas.periksaKamera(kameraSelesai, 80, true);

        List<Peralatan> daftarSelesai = new ArrayList<>();
        daftarSelesai.add(kameraSelesai);

        LayananPenyewaan layananSelesai =
            new LayananPenyewaan(daftarSelesai);

        try {
            TransaksiSewa transaksiSelesai = layananSelesai.sewa(
                pelanggan, kameraSelesai, 3,
                tanggalTes, strategiTes
            );

            petugas.periksaKamera(kameraSelesai, 80, true);

            layananSelesai.kembalikan(
                transaksiSelesai,
                tanggalTes.plusDays(3)
            );

            // Mencoba mengembalikan transaksi yang sama lagi
            layananSelesai.kembalikan(
                transaksiSelesai,
                tanggalTes.plusDays(3)
            );

            System.out.println(
                "Gagal: transaksi selesai diterima kembali"
            );

        } catch (AlatTidakTersediaException e) {
            System.out.println(
                "Kesalahan saat menyewa kamera selesai"
            );

        } catch (PengembalianTidakValidException e) {
            System.out.println(
                "Transaksi yang sudah selesai ditolak: true"
            );
        }


        System.out.println("\n=== PENGUJIAN SELESAI ===");
    }
}
