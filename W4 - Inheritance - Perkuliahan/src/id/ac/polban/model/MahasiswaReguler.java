package id.ac.polban.model;

// Inheritance: MahasiswaReguler mewarisi Mahasiswa
public class MahasiswaReguler extends Mahasiswa {

    private String kelas;

    // Gunakan super untuk memanggil konstruktor class induk
    public MahasiswaReguler(String nama, String nim, String kelas) {
        super(nama, nim); // super: memanggil konstruktor Mahasiswa
        this.kelas = kelas;
    }

    // Override toString untuk menambahkan informasi kelas
    @Override
    public String toString() {
        return super.toString() + "Jenis Mahasiswa: Reguler\nKelas: " + this.kelas + "\n";
    }
}
