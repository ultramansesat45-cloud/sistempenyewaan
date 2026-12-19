
package com.sewa.test;

import com.sewa.model.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AplikasiPenyewaan {

    private static final Scanner input = new Scanner(System.in);

    private static final List<Peralatan> daftarPeralatan =
        new ArrayList<>();

    private static final List<TransaksiSewa> daftarTransaksi =
        new ArrayList<>();

    private static Pelanggan pelanggan;
    private static Petugas petugas;
    private static LayananPenyewaan layanan;

    public static void main(String[] args) {

        inisialisasiData();
        menuUtama();
    }

    private static void inisialisasiData() {

        Kamera kamera1 = new Kamera(
            "K001", "Kamera DSLR", 150000, 80, true
        );

        Kamera kamera2 = new Kamera(
            "K002", "Kamera Mirrorless", 200000, 80, true
        );

        Lensa lensa1 = new Lensa(
            "L001", "Lensa 50mm", 75000, true, true
        );

        Lensa lensa2 = new Lensa(
            "L002", "Lensa Wide", 100000, true, true
        );

        petugas = new Petugas(
            "PT001", "Petugas", "08123456780", "PG001"
        );

        pelanggan = new Pelanggan(
            "P001", "Pelanggan", "08123456789", "ID001"
        );

        petugas.periksaKamera(kamera1, 80, true);
        petugas.periksaKamera(kamera2, 80, true);
        petugas.periksaLensa(lensa1, true, true);
        petugas.periksaLensa(lensa2, true, true);

        daftarPeralatan.add(kamera1);
        daftarPeralatan.add(kamera2);
        daftarPeralatan.add(lensa1);
        daftarPeralatan.add(lensa2);

        layanan = new LayananPenyewaan(daftarPeralatan);
    }

    private static void menuUtama() {

        int pilihan;

        do {
            System.out.println("\n==================================");
            System.out.println("    SISTEM PENYEWAAN PERALATAN");
            System.out.println("==================================");
            System.out.println("1. Lihat Daftar Peralatan");
            System.out.println("2. Sewa Peralatan");
            System.out.println("3. Kembalikan Peralatan");
            System.out.println("4. Lihat Status Peralatan");
            System.out.println("5. Keluar");
            System.out.println("==================================");

            pilihan = bacaAngka("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    tampilkanPeralatan();
                    break;

                case 2:
                    sewaPeralatan();
                    break;

                case 3:
                    kembalikanPeralatan();
                    break;

                case 4:
                    tampilkanStatus();
                    break;

                case 5:
                    System.out.println(
                        "Terima kasih telah menggunakan sistem."
                    );
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 5);
    }

    private static void tampilkanPeralatan() {

        System.out.println("\n========== DAFTAR PERALATAN ==========");

        for (Peralatan alat : daftarPeralatan) {
            System.out.println("--------------------------------------");
            System.out.println("Kode       : " + alat.getKode());
            System.out.println("Nama       : " + alat.getNama());
            System.out.println(
                "Tarif/Hari : Rp" + alat.getTarifHarian()
            );
            System.out.println(
                "Kelayakan  : "
                + (alat.isLayakSewa() ? "Layak" : "Tidak layak")
            );
            System.out.println(
                "Ketersediaan: "
                + (alat.isTersedia() ? "Tersedia" : "Sedang disewa")
            );
        }

        System.out.println("--------------------------------------");
    }

    private static void sewaPeralatan() {

        System.out.println("\n========== SEWA PERALATAN ==========");

        System.out.print("Masukkan nomor identitas: ");
        String identitas = input.nextLine();

        if (!pelanggan.verifikasiIdentitas(identitas)) {
            System.out.println("Identitas tidak valid.");
            return;
        }

        tampilkanPeralatan();

        System.out.print("\nMasukkan kode peralatan: ");
        String kode = input.nextLine();

        Peralatan alat = cariPeralatan(kode);

        if (alat == null) {
            System.out.println("Peralatan tidak ditemukan.");
            return;
        }

        if (!layanan.cekKetersediaan(alat)) {
            System.out.println(
                "Peralatan tidak tersedia atau belum layak."
            );
            return;
        }

        long hari = bacaAngka("Lama sewa (hari): ");

        if (hari <= 0) {
            System.out.println("Lama sewa tidak valid.");
            return;
        }

        System.out.println("\nPilih strategi denda:");
        System.out.println("1. Denda Harian");
        System.out.println("2. Denda Progresif");

        int pilihan = bacaAngka("Pilihan: ");

        StrategiDenda strategi;

        if (pilihan == 1) {
            strategi = new DendaHarian(0.10);
        } else if (pilihan == 2) {
            strategi = new DendaProgresif(0.10, 0.05);
        } else {
            System.out.println("Strategi tidak valid.");
            return;
        }

        try {
            LocalDate tanggalSewa = LocalDate.now();

            TransaksiSewa transaksi = layanan.sewa(
                pelanggan,
                alat,
                hari,
                tanggalSewa,
                strategi
            );

            daftarTransaksi.add(transaksi);

            System.out.println("\nPENYEWAAN BERHASIL");
            System.out.println("Nama alat     : " + alat.getNama());
            System.out.println("Tanggal sewa  : " + tanggalSewa);
            System.out.println("Lama sewa     : " + hari + " hari");
            System.out.println(
                "Jatuh tempo   : " + transaksi.getJatuhTempo()
            );
            System.out.println(
                "Biaya sewa    : Rp" + transaksi.getBiayaSewa()
            );

        } catch (AlatTidakTersediaException e) {
            System.out.println("Penyewaan gagal: " + e.getMessage());
        }
    }

    private static void kembalikanPeralatan() {

        System.out.println("\n========== PENGEMBALIAN ==========");

        List<TransaksiSewa> transaksiAktif = new ArrayList<>();

        for (TransaksiSewa transaksi : daftarTransaksi) {
            if (transaksi.getTanggalKembali() == null) {
                transaksiAktif.add(transaksi);
            }
        }

        if (transaksiAktif.isEmpty()) {
            System.out.println("Tidak ada transaksi aktif.");
            return;
        }

        for (int i = 0; i < transaksiAktif.size(); i++) {
            TransaksiSewa transaksi = transaksiAktif.get(i);

            System.out.println(
                (i + 1) + ". "
                + transaksi.getPeralatan().getNama()
                + " | Jatuh tempo: "
                + transaksi.getJatuhTempo()
            );
        }

        int nomor = bacaAngka("Pilih transaksi: ");

        if (nomor < 1 || nomor > transaksiAktif.size()) {
            System.out.println("Nomor transaksi tidak valid.");
            return;
        }

        TransaksiSewa transaksi = transaksiAktif.get(nomor - 1);
        Peralatan alat = transaksi.getPeralatan();

        try {
            // Pemeriksaan peralatan sebelum dikembalikan
            if (alat instanceof Kamera) {
                petugas.periksaKamera(
                    (Kamera) alat, 80, true
                );
            } else if (alat instanceof Lensa) {
                petugas.periksaLensa(
                    (Lensa) alat, true, true
                );
            }

            System.out.print(
                "Tanggal kembali (YYYY-MM-DD): "
            );

            LocalDate tanggalKembali =
                LocalDate.parse(input.nextLine());

            double total = layanan.kembalikan(
                transaksi,
                tanggalKembali
            );

            System.out.println("\nPENGEMBALIAN BERHASIL");
            System.out.println(
                "Peralatan       : " + alat.getNama()
            );
            System.out.println(
                "Biaya sewa      : Rp" + transaksi.getBiayaSewa()
            );
            System.out.println(
                "Denda           : Rp" + transaksi.getDenda()
            );
            System.out.println(
                "Total pembayaran: Rp" + total
            );

        } catch (PengembalianTidakValidException e) {
            System.out.println(
                "Pengembalian gagal: " + e.getMessage()
            );
        } catch (java.time.format.DateTimeParseException e) {
            System.out.println("Format tanggal tidak valid.");
        }
    }

    private static void tampilkanStatus() {

        System.out.println("\n========== STATUS PERALATAN ==========");

        for (Peralatan alat : daftarPeralatan) {

            System.out.println("--------------------------------------");
            System.out.println("Kode : " + alat.getKode());
            System.out.println("Nama : " + alat.getNama());

            System.out.println(
                "Status: "
                + (alat.isTersedia() ? "Tersedia" : "Sedang disewa")
            );
        }

        System.out.println("--------------------------------------");
    }

    private static Peralatan cariPeralatan(String kode) {

        for (Peralatan alat : daftarPeralatan) {
            if (alat.getKode().equalsIgnoreCase(kode)) {
                return alat;
            }
        }

        return null;
    }

    private static int bacaAngka(String pesan) {

        System.out.print(pesan);

        try {
            return Integer.parseInt(input.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
