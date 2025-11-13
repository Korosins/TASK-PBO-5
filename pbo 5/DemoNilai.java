import java.util.Scanner;

public class DemoNilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("===== Tampilan Input =====");
        
        // 1. Input NPM
        System.out.print("NPM             : ");
        String npm = input.nextLine();

        // 2. Input Nama
        System.out.print("Nama Mahasiswa  : ");
        String nama = input.nextLine();

        // 3. Input Nilai Kehadiran/Absen (10%)
        System.out.print("Nilai Kehadiran : ");
        double kehadiran = input.nextDouble();

        // 4. Input Nilai Tugas (20%)
        System.out.print("Nilai Tugas     : ");
        double tugas = input.nextDouble();

        // 5. Input Nilai UTS (30%)
        System.out.print("Nilai UTS       : ");
        double uts = input.nextDouble();

        // 6. Input Nilai UAS (40%)
        System.out.print("Nilai UAS       : ");
        double uas = input.nextDouble();
        
        input.close();

        // Membuat objek Mahasiswa dengan data input
        Mahasiswa mhs = new Mahasiswa(npm, nama, kehadiran, tugas, uts, uas);

        // 1. Hitung Nilai Akhir
        mhs.hitungNilaiAkhir();
        
        // 2. Tampilkan Output
        mhs.tampilkanOutput();
    }
}