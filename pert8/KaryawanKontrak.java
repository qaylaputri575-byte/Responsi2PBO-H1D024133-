public interface KaryawanKontrak {

    // method abstrak
    double hitungGaji(int jamKerja);
    void perpanjangKontrak(int durasiBulan);

    // default method
    default String getStatusCuti() {
        return "Tersedia 12 hari";
    }
}
