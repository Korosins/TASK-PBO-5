public class Mahasiswa {
    // Variabel Instan
    private String npm;
    private String namaMahasiswa;
    private double nilaiKehadiran;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;
    private double nilaiAkhir;
    private String grade;
    private String keterangan;

    // Constructor untuk inisialisasi semua nilai input
    public Mahasiswa(String npm, String nama, double kehadiran, double tugas, double uts, double uas) {
        this.npm = npm;
        this.namaMahasiswa = nama;
        this.nilaiKehadiran = kehadiran;
        this.nilaiTugas = tugas;
        this.nilaiUTS = uts;
        this.nilaiUAS = uas;
    }

    // Method untuk menghitung Nilai Akhir (sesuai ketentuan soal)
    public void hitungNilaiAkhir() {
        // Ketentuan Soal: Nilai akhir: (10% x Nilai Absen) + (20% x Nilai Tugas) + (30% x Nilai UTS) + (40% x Nilai UAS)
        // Catatan: Asumsi Nilai Absen = Nilai Kehadiran.
        
        double pKehadiran = nilaiKehadiran * 0.10;
        double pTugas = nilaiTugas * 0.20;
        double pUTS = nilaiUTS * 0.30;
        double pUAS = nilaiUAS * 0.40;
        
        this.nilaiAkhir = pKehadiran + pTugas + pUTS + pUAS;
        
        tentukanGradeDanKeterangan();
    }
    
    // Method untuk menentukan Grade dan Keterangan (sesuai ketentuan soal)
    private void tentukanGradeDanKeterangan() {
        if (nilaiAkhir >= 76) {
            this.grade = "A";
            this.keterangan = "ISTIMEWA";
        } else if (nilaiAkhir >= 66) {
            this.grade = "B";
            this.keterangan = "BAIK";
        } else if (nilaiAkhir >= 56) {
            this.grade = "C";
            this.keterangan = "CUKUP";
        } else if (nilaiAkhir >= 46) {
            this.grade = "D";
            this.keterangan = "KURANG";
        } else { // 0 - 45
            this.grade = "E";
            this.keterangan = "KURANG SEKALI";
        }
    }

    // Method untuk menampilkan semua Output
    public void tampilkanOutput() {
        System.out.println("\n===== Tampilan Output =====");
        System.out.println("NPM Mahasiswa  : " + this.npm);
        System.out.println("Nama Mahasiswa : " + this.namaMahasiswa);
        System.out.println("Nilai Rata-rata: " + String.format("%.2f", this.nilaiAkhir));
        System.out.println("Grade          : " + this.grade);
        System.out.println("Keterangan     : " + this.keterangan);
        System.out.println("===========================");
    }
}