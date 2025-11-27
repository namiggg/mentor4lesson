import java.util.Scanner;

public class PhoneBattery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("telefonun batareya %ni daxil edin");
        int batareya = sc.nextInt();
        while(batareya>0){
            System.out.println("cari %: "+batareya);
            batareya-=10;
        }
        System.out.println( "Telefon söndü. Zəhmət olmasa enerji yığın.");
    }
}
