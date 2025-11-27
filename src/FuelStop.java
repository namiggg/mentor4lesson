import java.util.Scanner;

public class FuelStop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("baslangic yanacaq seviyyesini daxil edin:");
        int seviyye = sc.nextInt();
        System.out.println("hedef yanacagi teyin edin:");
        int hedef = sc.nextInt();
        while(true){
            System.out.println("cari yanacaq: "+seviyye);
            System.out.println("elave edilecek yanacagi daxil edin:");
            int l = sc.nextInt();
            seviyye+=l;
            if(seviyye>=hedef){
                System.out.println("Yanacaq hədəfə çatdı. Səfərə davam!");
                break;
            }
        }
    }
}
