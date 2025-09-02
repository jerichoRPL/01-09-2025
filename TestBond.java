import java.util.Scanner;

public class TestBond {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Bond bond1 = new Bond();

        System.out.print("Masukkan nama obligasi : ");
        bond1.nama = input.nextLine();

        System.out.print("Masukkan saldo awal    : ");
        bond1.saldo = input.nextDouble();

        System.out.print("Masukkan lama termin (1-60 bulan) : ");
        int lama = input.nextInt();
        bond1.LamaWaktuDanBunga(lama);

        System.out.println("\n--- Simulasi Obligasi ---");
        
        for (int i = 1; i <= 3; i++) {
            System.out.println("\nBulan ke-" + i);
            bond1.tambahBunga();
        }

        input.close();
    }
}
    
    

