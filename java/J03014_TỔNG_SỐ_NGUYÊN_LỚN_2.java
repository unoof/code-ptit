import java.math.BigInteger;
import java.util.Scanner;

public class J03014_TỔNG_SỐ_NGUYÊN_LỚN_2 {
    public static void func(Scanner scan) {
        String a = scan.nextLine().trim();
        String b = scan.nextLine().trim();
        
        BigInteger A = new BigInteger(a);
        BigInteger B = new BigInteger(b);

        String ans = A.add(B).toString();
        System.out.println(ans);
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}