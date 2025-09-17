package id.ac.polban.model;

// Inheritance: MahasiswaTransfer mewarisi Mahasiswa
public class MahasiswaTransfer extends Mahasiswa {

    private String asalUniversitas;

    // Gunakan super untuk memanggil konstruktor class induk
    public MahasiswaTransfer(String nama, String nim, String asalUniversitas) {
        super(nama, nim); // super: memanggil konstruktor Mahasiswa
        this.asalUniversitas = asalUniversitas;
    }

    // Override toString untuk menambahkan informasi asal universitas
    @Override
    public String toString() {
        return super.toString() + "Jenis Mahasiswa: Transfer\nAsal Universitas: " + this.asalUniversitas + "\n";
    }
}
