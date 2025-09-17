package id.ac.polban.model;

public class MataKuliah {
    private String namaMataKuliah;
    private String dosen;
    private int sks;
    private static int totalSks = 0; // Static: Mengakumulasi total SKS semua mata kuliah

    public MataKuliah(String namaMataKuliah, String dosen, int sks) {
        this.namaMataKuliah = namaMataKuliah;
        this.dosen = dosen;
        this.sks = sks;
        totalSks += sks; // Tambah SKS ke total saat objek dibuat
    }

    // Metode Getter dan Setter
    public int getSks() {
        return this.sks;
    }

    public void setSks(int sks) {
        totalSks -= this.sks; // Kurangi SKS lama dari total
        this.sks = sks; // Update SKS baru
        totalSks += sks; // Tambah SKS baru ke total
    }

    public String getNamaMataKuliah() {
        return this.namaMataKuliah;
    }

    public String getDosen() {
        return this.dosen;
    }

    // Metode Static: Mengakses variabel static
    public static int getTotalSks() {
        return totalSks;
    }

    @Override
    public String toString() {
        return "Nama Mata Kuliah: " + this.namaMataKuliah + "\nNama Dosen: " + this.dosen + "\nSks: " + this.sks;
    }
}
