package id.ac.polban.service;

import id.ac.polban.model.Mahasiswa;
import id.ac.polban.model.MataKuliah;
import id.ac.polban.model.MahasiswaReguler;
import id.ac.polban.model.MahasiswaTransfer;

public class Main {
    public static void main(String[] args) {
        // objek Mahasiswa Reguler (Inheritance + super)
        Mahasiswa mhs1 = new MahasiswaReguler("Ersya", "241511072", "IF-2A");
        Mahasiswa mhs2 = new MahasiswaReguler("Hasby", "241511073", "IF-2B");

        // objek Mahasiswa Transfer (Inheritance + super)
        Mahasiswa mhs3 = new MahasiswaTransfer("Satria", "241511074", "Politeknik Ciwaruga");

        // objek MataKuliah
        MataKuliah mk1 = new MataKuliah("PBO", "Pa Ardian", 3);
        MataKuliah mk2 = new MataKuliah("Basis Data", "Pa Ade Chandra", 4);
        MataKuliah mk3 = new MataKuliah("Proyek 3", "Pa Lukman", 3);
        MataKuliah mk4 = new MataKuliah("Aljabar Linear", "Pa Rizqi", 2);
        MataKuliah mk5 = new MataKuliah("Matematika Diskrit", "Pa ST", 3);
        MataKuliah mk6 = new MataKuliah("Komputer Grafik", "Pa Yudhi",3);

        // Tambah mata kuliah ke mahasiswa
        mhs1.tambahMataKuliah(mk1);
        mhs1.tambahMataKuliah(mk2);
        mhs1.tambahMataKuliah(mk3);
        mhs1.tambahMataKuliah(mk6);

        mhs2.tambahMataKuliah(mk3);
        mhs2.tambahMataKuliah(mk4);
        mhs2.tambahMataKuliah(mk5);
        mhs2.tambahMataKuliah(mk6);

        mhs3.tambahMataKuliah(mk1);
        mhs3.tambahMataKuliah(mk2);
        mhs3.tambahMataKuliah(mk4);
        mhs3.tambahMataKuliah(mk5);

        // Tampilkan informasi
        System.out.println(mhs1);
        System.out.println("--------------------");
        System.out.println(mhs2);
        System.out.println("--------------------");
        System.out.println(mhs3);
        System.out.println("--------------------");

        // Akses total SKS melalui metode static dari kelas MataKuliah
        System.out.println("Total SKS Semua Mata Kuliah di Sistem: " + MataKuliah.getTotalSks());
    }
}
