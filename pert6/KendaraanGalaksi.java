public abstract class KendaraanGalaksi {

    // ==========================================================
    // ATRIBUT/STATE
    // ==========================================================
    private String namaKendaraan;
    private int levelEnergi;
    private int kapasitasPenumpang;

    // ==========================================================
    // CONSTRUCTOR
    // ==========================================================
    public KendaraanGalaksi(String namaKendaraan, int kapasitasPenumpang) {
        this.namaKendaraan = namaKendaraan;
        this.kapasitasPenumpang = kapasitasPenumpang;
        this.levelEnergi = 100;
    }

    // ==========================================================
    // GETTER
    // ==========================================================
    public String getNamaKendaraan() { return namaKendaraan; }
    public int getLevelEnergi() { return levelEnergi; }
    public int getKapasitasPenumpang() { return kapasitasPenumpang; }

    // ==========================================================
    // METHOD BIASA
    // ==========================================================
    public final void tampilStatus() {
        System.out.println(
                namaKendaraan + " | Energi: " + levelEnergi + "% | Kapasitas: " + kapasitasPenumpang + " awak"
        );
    }

    // ==========================================================
    // ABSTRACT METHOD
    // ==========================================================
    public abstract void aktifkanMesin();
    public abstract void jelajah(int jarak);
    public abstract void isiEnergi(int jumlah);

    // Setter energi (untuk internal subclass)
    protected void setEnergi(int energiBaru) {
        if (energiBaru > 100) energiBaru = 100;
        if (energiBaru < 0) energiBaru = 0;
        this.levelEnergi = energiBaru;
    }
}
