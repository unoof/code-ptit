import java.util.Scanner;

public class J03018_TÌM_SỐ_DƯ {
    public static void func(Scanner scan) {
        String n = scan.next();
        if (n.length() == 1) {
            n = "0" + n;
        }
        System.out.println(Integer.valueOf(n.substring(n.length()-2))%4 == 0 ? 4 : 0);
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int t = scan.nextInt();
        scan.nextLine();
        for (int i = 1; i <= t; i++) {
            func(scan);
        }

        scan.close();
    }
}