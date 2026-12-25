import java.math.BigInteger;
import java.util.Scanner;

public class J03012_TỔNG_SỐ_NGUYÊN_LỚN_1 {
    public static void func(Scanner scan) {
        String a = scan.next();
        String b = scan.next();
        
        BigInteger A = new BigInteger(a);
        BigInteger B = new BigInteger(b);

        String ans = A.add(B).toString();
        System.out.println(ans);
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