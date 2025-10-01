import java.util.Scanner;
import java.util.Random;

public class GameRPS {
    private Scanner input = new Scanner(System.in);
    private Random random = new Random();
    private String[] pilihan = {"Batu", "Gunting", "Kertas"};

    private int skorUser = 0;
    private int skorKomputer = 0;

    public void mulai() {
        System.out.println("=== GAME BATU - GUNTING - KERTAS ===");
        boolean lanjut = true;

        while (lanjut) {
            tampilkanMenu();
            int pilihanUser = input.nextInt();

            switch (pilihanUser) {
                case 0:
                case 1:
                case 2:
                    mainkanRonde(pilihanUser);
                    break;
                case 9:
                    System.out.println("Keluar dari permainan...");
                    lanjut = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid! Coba lagi.");
            }
        }

        tampilkanSkorAkhir();
    }

    private void tampilkanMenu() {
        System.out.println("\nPilih salah satu: ");
        System.out.println("0 = Batu, 1 = Gunting, 2 = Kertas");
        System.out.println("9 = Keluar");
        System.out.print("Masukkan pilihanmu: ");
    }

    private void mainkanRonde(int pilihanUser) {
        int pilihanKomputer = random.nextInt(3);

        System.out.println("Kamu memilih: " + pilihan[pilihanUser]);
        System.out.println("Komputer memilih: " + pilihan[pilihanKomputer]);

        if (pilihanUser == pilihanKomputer) {
            System.out.println("Hasil: SERI!");
        } else if ((pilihanUser == 0 && pilihanKomputer == 1) ||
                   (pilihanUser == 1 && pilihanKomputer == 2) ||
                   (pilihanUser == 2 && pilihanKomputer == 0)) {
            System.out.println("Hasil: KAMU MENANG!");
            skorUser++;
        } else {
            System.out.println("Hasil: KAMU KALAH!");
            skorKomputer++;
        }

        tampilkanSkorSementara();
    }

    private void tampilkanSkorSementara() {
        System.out.println("Skor saat ini -> Kamu: " + skorUser + " | Komputer: " + skorKomputer);
    }

    private void tampilkanSkorAkhir() {
        System.out.println("\n=== SKOR AKHIR ===");
        System.out.println("Kamu: " + skorUser);
        System.out.println("Komputer: " + skorKomputer);

        if (skorUser > skorKomputer) {
            System.out.println("Selamat, kamu menang besar!");
        } else if (skorUser < skorKomputer) {
            System.out.println("Yah, komputer lebih unggul kali ini.");
        } else {
            System.out.println("Hasil akhir seri!");
        }
    }
}
