import java.util.Arrays;
import java.util.Comparator;

class analisisMesin {
    public static void main(String[] args) {

        defaultMesin[] data = new defaultMesin[5];

        data[0] = new mesinMotor("Honda Supra X", 125, "Bebek");
        data[1] = new mesinTraktor("Kubota MX5200", 520, 4.5);
        data[2] = new mesinTraktorListrik("EcoTrac Z900", 300, 4.2, 70);
        data[3] = new mesinMotor("Yamaha R25", 250, "Sport");
        data[4] = new mesinTraktorListrik("Volta FarmX", 300, 3.5, 80);

        System.out.println("=== DATA MESIN MEGATECH ===");

        for (defaultMesin m : data) {
            m.tampilInfo();
            System.out.println("Kategori: " + m.kategoriMesin());
            System.out.println("Performa: " + m.nilaiPerforma());
            System.out.println();
        }

        System.out.println("=== SUARA MESIN ===");
        for (defaultMesin m : data) {
            System.out.print(m.namaMesin + " → ");

            if (m instanceof mesinMotor) {
                ((mesinMotor) m).suaraMesin();
            } else if (m instanceof mesinTraktorListrik) {
                ((mesinTraktorListrik) m).suaraMesin();
            } else if (m instanceof mesinTraktor) {
                ((mesinTraktor) m).suaraMesin();
            } else {
                System.out.println("(Tidak ada suara khusus)");
            }
        }

        System.out.println("\n=== MESIN PERFORMA TERTINGGI ===");

        defaultMesin terbaik = data[0];
        for (defaultMesin m : data) {
            if (m.nilaiPerforma() > terbaik.nilaiPerforma()) {
                terbaik = m;
            }
        }
        System.out.println(terbaik.namaMesin + " → " + terbaik.nilaiPerforma());

        System.out.println("\n=== TOP 3 MESIN TERBAIK ===");

        Arrays.sort(data, Comparator.comparingDouble(defaultMesin::nilaiPerforma).reversed());

        for (int i = 0; i < 3; i++) {
            System.out.println((i + 1) + ". " + data[i].namaMesin +
                    " → " + data[i].nilaiPerforma());
        }
    }
}
