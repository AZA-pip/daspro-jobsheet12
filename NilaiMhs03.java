import java.util.Scanner;
public class NilaiMhs03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jml_Mhs = 0;
        int jml_lulus = 0;
        int jml_tlulus = 0;
        String jawab;

        double kuis = 0;
        double UTS = 0;
        double UAS = 0;
        double tugas = 0;

        do {
            System.out.print("Masukkan nama mahasiswa: ");
            String nama = sc.nextLine();
            do {
                System.out.print("Masukkan nilai kuis: ");
                kuis = sc.nextDouble();
                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid , ulangi (0-100)");
                }
            } while (kuis < 0 || kuis > 100);
            do {
                System.out.print("Masukkan nilai UTS: ");
                UTS = sc.nextDouble();
                if (UTS < 0 || UTS > 100) {
                    System.out.println("Nilai tidak valid , ulangi (0-100)");
                }
            } while (UTS < 0 || UTS > 100);
            do {
                System.out.print("Masukkan nilai UAS: ");
                UAS = sc.nextDouble();
                if (UAS < 0 || UAS > 100) {
                    System.out.println("Nilai tidak valid , ulangi (0-100)");
                }
            } while (UAS < 0 || UAS > 100);

            // Input 5 nilai tugas
            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                do {
                    System.out.print("Masukkan nilai tugas : " + i);
                    tugas = sc.nextDouble();
                    if (tugas < 0 || tugas > 100) {
                        System.out.println("Nilai tidak valid , ulangi (0-100)");
                    }
                } while (tugas < 0 || tugas > 100);
                totalTugas += tugas;
            }
            double rataTugas = totalTugas / 5;
            sc.nextLine(); // buang sisa enter di buffer

            // Panggil kedua function
            double NA = hitungNilaiAkhir(kuis, UTS, UAS, rataTugas);
            String status = tentukanStatus(NA);

            System.out.println("Nama        : " + nama);
            System.out.println("Nilai Akhir : "+ NA);
            System.out.println("Status      : " + status);

            jml_Mhs++;
            if (status.equals("LULUS")) {
                jml_lulus++;
            } else {
                jml_tlulus++;
            }

            System.out.println("Tambah mahasiswa? (y/t):");
            jawab = sc.nextLine().trim();

        } while (jawab.equalsIgnoreCase("y"));

        System.out.println("Jumlah mahasiswa  : " + jml_Mhs);
        System.out.println("Jumlah lulus      : " + jml_lulus);
        System.out.println("Jumlah tidak lulus: " + jml_tlulus);

        sc.close();
    }

    
    static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    
}