import java.util.Scanner;

public class J03016_CHIA_HẾT_CHO_11 {
    public static void func(Scanner scan) {
        String s = scan.next();

        int even = 0;
        int odd = 0;
        for (int i = 0; i < s.length(); i++) {
            if (i%2 == 0) {
                odd += s.charAt(i) - '0';
            }
            else {
                even += s.charAt(i) - '0';
            }
        }

        System.out.println((even-odd)%11 == 0 ? 1 : 0);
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