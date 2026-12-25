import java.util.Scanner;

public class J02035_QUAY_PHẢI {
    public static void func(Scanner scan) {
        int n = scan.nextInt();
        long[] A = new long[n];

        for (int i = 0; i < A.length; i++) {
            A[i] = scan.nextLong();
        }

        int count = 1;
        for (int i = 0; i < A.length-1; i++) {
            if (A[i] < A[i+1]) {
                count++;
            }
            else {
                break;
            }
        }

        System.out.println(count == n ? 0 : count);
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