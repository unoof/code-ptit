import java.util.Scanner;

public class J02028_DÃY_CON_LIÊN_TIẾP_TỔNG_BẰNG_K {
    public static void func(Scanner scan) {
        int n = scan.nextInt();
        long k = scan.nextLong();
        long[] A = new long[n];
        for (int i = 0; i < A.length; i++) {
            A[i] = scan.nextLong();
        }

        long total = 0;
        int left = 0;
        for (int right = 0; right < A.length; right++) {
            total += A[right];
            while (total > k && left <= right) {
                total -= A[left++];
            }

            if (total == k && left <= right) {
                System.out.println("YES");
                return;
            }
        }
        System.out.println("NO");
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