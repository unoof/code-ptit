import java.util.Arrays;
import java.util.Scanner;

public class J02033_ĐẢO_DẤU {
    public static void func(Scanner scan) {
        int n = scan.nextInt();
        int k = scan.nextInt();
        int[] A = new int[n];
        for (int i = 0; i < A.length; i++) {
            A[i] = scan.nextInt();
        }

        Arrays.sort(A);
        for (int i = 0; i < n && k > 0; i++) {
            if (A[i] < 0) {
                A[i] = -A[i];
                k--;
            }
            else {
                break;
            }
        }

        if (k%2 == 1) {
            Arrays.sort(A);
            A[0] = -A[0];
        }
        
        long total = 0;
        for (int i : A) {
            total += i;
        }
        System.out.println(total);
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}