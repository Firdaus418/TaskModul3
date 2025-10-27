import java.util.Scanner;

public class Nasgor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hargaNasgor = 12000 ;
        int hargaTeh = 6000;
        System.out.print("jumlah nasgor: ");
        int nasgor = sc.nextInt();
        System.out.println("jumlah teh: ");
        int teh = sc.nextInt();
        double total = (hargaNasgor * nasgor) + (teh * hargaTeh);
        System.out.println(total);
        if (total > 100000) {
            total = total * 0.9;
        }
    }
}
