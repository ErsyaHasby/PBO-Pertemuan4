package id.ac.polban.model;

import java.util.ArrayList;
import java.util.List;

public class Mahasiswa {
    private String nama;
    private String nim;
    private List<MataKuliah> daftarMataKuliah;
    private static int jumlahMahasiswa = 0; // Static: Menghitung total objek Mahasiswa

    public Mahasiswa(String nama, String nim) {
        this.nama = nama;
        this.nim = nim;
        this.daftarMataKuliah = new ArrayList<>();
        jumlahMahasiswa++; // Increment saat objek Mahasiswa baru dibuat
    }

    // Relasi Agregasi: Mahasiswa "memiliki" daftar MataKuliah
    public void tambahMataKuliah(MataKuliah mk) {
        this.daftarMataKuliah.add(mk);
    }

    public List<MataKuliah> getDaftarMataKuliah() {
        return this.daftarMataKuliah;
    }

    // Metode Getter
    public String getNama() {
        return this.nama;
    }

    public String getNim() {
        return this.nim;
    }

    // Metode Static: Mengakses variabel static
    public static int getJumlahMahasiswa() {
        return jumlahMahasiswa;
    }

    public int hitungTotalSks() {
        int total = 0;
        for (MataKuliah mk : daftarMataKuliah) {
            total += mk.getSks();
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("Nama : " + this.nama + "\nNIM : " + this.nim + "\nDaftar Mata Kuliah:\n");
        for (MataKuliah mk : daftarMataKuliah) {
            result.append("- ").append(mk.getNamaMataKuliah()).append(" (").append(mk.getSks()).append(" SKS)\n");
        }
        result.append("Total SKS Mahasiswa: ").append(hitungTotalSks()).append("\n");
        result.append("Total Mahasiswa di Sistem: ").append(getJumlahMahasiswa()).append("\n");
        return result.toString();
    }
}
