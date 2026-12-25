import java.util.Scanner;

public class J03032_ĐẢO_TỪ {
    public static String rev(String s) {
        return new StringBuilder(s).reverse().toString();
    }
    public static void func(Scanner scan) {
        String[] s = scan.nextLine().split(" ");
        for (String string : s) {
            System.out.print(rev(string)+" ");
        }
        System.out.println();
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