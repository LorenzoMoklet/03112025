import java.util.Scanner;

public class UKLMudah1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        System.out.print("Masukkan jarak tempuh (km): ");
        double jarak = input.nextDouble();

        System.out.print("Masukkan panjang (cm): ");
        double panjang = input.nextDouble();

        System.out.print("Masukkan lebar (cm): ");
        double lebar = input.nextDouble();

        System.out.print("Masukkan tinggi (cm): ");
        double tinggi = input.nextDouble();


        double volume = panjang * lebar * tinggi;

        
        double biayaPerKg;
        if (jarak <= 10) {
            biayaPerKg = 4250;
        } else {
            biayaPerKg = 6000;
        }

       

        
        double biayaTambahan = 0;
        if (volume > 100) {
            biayaTambahan = 50000;
        }

        
    

        
        System.out.println("=== RINCIAN BIAYA PENGIRIMAN ===");
        System.out.println("Volume paket: " + volume + " cm³");
        System.out.println("Biaya per kg: Rp " + biayaPerKg);
        System.out.println("Biaya tambahan volume: Rp " + biayaTambahan);
        double totalBiaya = biayaPerKg + biayaTambahan;
        System.out.println("Total biaya pengiriman: Rp " + totalBiaya);
        
    }
}

