/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package belajarSc;
import java.util.Scanner;

public class BelajarSc {

    public static void main(String[] args) {
        int paketMakan;

        Scanner in = new Scanner(System.in);
        System.out.print("Pilihan : \n 1. Paket Ayam \n 2. Paket Ikan \n 3. Paket Daging \n 4. Paket Sayur \n Masukan pilihan : ");
        paketMakan = in.nextInt();

        switch (paketMakan) {
            case 1:
                System.out.println("Paket Ayam dengan Harga Rp.15.000");
                break;
            case 2:
                System.out.println("Paket Ikan dengan Harga Rp.20.000");
                break;
            case 3:
                System.out.println("Paket Daging dengan Harga Rp.30.000");
                System.out.print("Berapa paket daging yang ingin dibeli? ");
                int jumlah = in.nextInt();
                int hargaPaketDaging = 30_000;
                int total;

                if (jumlah >= 3) {
                    int potongan = 5_000;
                    total = hargaPaketDaging * jumlah - potongan;
                    System.out.println("Anda mendapatkan potongan sebesar Rp." + potongan);
                    System.out.println("Total harga setelah potongan: Rp." + total);
                } else {
                    total = hargaPaketDaging * jumlah;
                    System.out.println("Total harga: Rp." + total);
                }
                break;
            case 4:
                System.out.println("Paket Sayur dengan Harga Rp.10.000");
                break;
            default:
                System.out.println("Pilihan tidak valid");
                break;
        }
    }
}