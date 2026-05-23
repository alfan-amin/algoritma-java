import java.util.Scanner;

public class GajiKaryawan {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)){

            char golongan;
            int jamLembur;
            double gajiPokok = 0;
            double persenLembur = 0;
            double gajiLembur;
            double jumlahPenghasilan;

            System.out.print("Masukkan Golongan Karyawan (A/B/C): ");
            golongan = input.next().charAt(0);

            System.out.print("Masukkan Jam Lembur: ");
            jamLembur = input.nextInt();

            // Menentukan gaji pokok berdasarkan golongan
            if (golongan == 'A' || golongan == 'a') {
                gajiPokok = 5000000;
            } else if (golongan == 'B' || golongan == 'b') {
                gajiPokok = 6500000;
            } else if (golongan == 'C' || golongan == 'c') {
                gajiPokok = 9500000;
            } else {
                System.out.println("Golongan tidak valid!");
                return;
            }

            // Menentukan persentase lembur
            if (jamLembur == 1) {
                persenLembur = 0.30;
            } else if (jamLembur == 2) {
                persenLembur = 0.32;
            } else if (jamLembur == 3) {
                persenLembur = 0.34;
            } else if (jamLembur == 4) {
                persenLembur = 0.36;
            } else if (jamLembur >= 5) {
                persenLembur = 0.38;
            } else {
                persenLembur = 0;
            }

            // Menghitung gaji lembur dan total penghasilan
            gajiLembur = jamLembur * persenLembur * gajiPokok;
            jumlahPenghasilan = gajiPokok + gajiLembur;

            System.out.println();
            System.out.printf("Gaji Pokok         : Rp. %,.0f%n", gajiPokok);
            System.out.printf("Gaji Lembur        : Rp. %,.0f%n", gajiLembur);
            System.out.printf("Jumlah Penghasilan : Rp. %,.0f%n", jumlahPenghasilan);
        }
    }
}