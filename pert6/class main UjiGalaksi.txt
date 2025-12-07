public class UjiGalaksi {
    public static void main(String[] args) {

        System.out.println("=== UJI SISTEM KENDARAAN GALAKSI ===\n");

        // ==========================================================
        // PEMBUATAN OBJEK
        // ==========================================================
        PesawatTempur p1 = new PesawatTempur("Astra-Fury", 2, 8);
        KapalEksplorasi k1 = new KapalEksplorasi("Voyager X", 10, 4);

        // ==========================================================
        // PESAWAT TEMPUR
        // ==========================================================
        System.out.println("--- PESAWAT TEMPUR ---");
        p1.aktifkanMesin();
        p1.jelajah(10);
        p1.jelajah(30);
        p1.tembakRudal(3);
        p1.tampilStatus();

        // ==========================================================
        // KAPAL EKSPLORASI
        // ==========================================================
        System.out.println("\n--- KAPAL EKSPLORASI ---");
        k1.aktifkanMesin();
        k1.jelajah(15);
        k1.scanPlanet("Kepler-442b");
        k1.tampilStatus();
    }
}
