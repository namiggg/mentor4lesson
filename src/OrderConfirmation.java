import java.util.Scanner;

public class OrderConfirmation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isConfirmed = false;
        do{
            System.out.println("Sifarişinizi son dəfə nəzərdən keçirin. Ümumi məbləğ: 85 AZN");
            System.out.println("Sifarişi təsdiqləyirsiniz? (yes/no)");
            String answer = sc.nextLine();
            if(answer.equalsIgnoreCase("yes")){
                System.out.println("Sifariş Təsdiqləndi! Göndərilmə prosesinə başlandı.");
                isConfirmed = true;
                break;
            }
            else{
                System.out.println("Sifariş təsdiqlənmədi. Zəhmət olmasa yenidən cəhd edin.");
            }

        }while(isConfirmed!=true);
    }
}
