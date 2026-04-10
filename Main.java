package akademis;

public class Main {
    public static void main(String[] args) {
        
        // Membuat objek Mahasiswa
        Mahasiswa mhs = new Mahasiswa("2410010375", "Fija Mushofaini", 3.80, 4);
        
        // Membuat objek MataKuliah
        MataKuliah mk = new MataKuliah("IF101", "Pemrograman Java");
        
        // Menampilkan data
        System.out.println("=== Data Mahasiswa ===");
        mhs.tampilData();
        
        System.out.println("\n=== Mata Kuliah ===");
        mk.tampilMatkul();
    }
}