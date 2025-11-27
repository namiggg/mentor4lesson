import java.util.Scanner;

public class BookShelver {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.println("sayi daxil edin:");
        int say = sc.nextInt();
        for(int i = 1 ; i<=say;i++){
            System.out.println("kitab # "+i+" refe qouyuldu ve nomrelendi.");
        }
        System.out.println("butun "+say+" kitab refe qoyuldu ve nomrelendi");
    }
}
