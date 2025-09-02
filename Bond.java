public class Bond {
    public String nama;
    public double saldo,bunga;
    public int lama,sisa;

     public void LamaWaktuDanBunga(int bulan) {
        if (bulan >= 0 && bulan < 12) {
            bunga = 0.005;
        } else if (bulan >= 12 && bulan < 24) {
            bunga = 0.010;
        } else if (bulan >= 24 && bulan < 36) {
            bunga = 0.015;
        } else if (bulan >= 36 && bulan < 48) {
            bunga = 0.020;
        } else if (bulan >= 48 && bulan <= 60) {
            bunga = 0.025;
        } else {
            System.out.println("Lama termin tidak valid");
            bulan = 0;
        }
        lama = bulan;
        sisa = bulan;
     }

 public void tambahBunga() {
        if (sisa > 0) {
            saldo += saldo * bunga / 12;
            sisa--;

            System.out.println("Saldo sekarang   : " + saldo);
            System.out.println("Bunga per tahun  : " + bunga);
            System.out.println("Sisa bulan       : " + sisa);
        } else {
            System.out.println("Obligasi sudah jatuh tempo");
        }
        
    }

    
    

    


        
    }
    

