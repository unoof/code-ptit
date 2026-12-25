import java.util.Arrays;
import java.util.Scanner;

public class J03015_HIỆU_SỐ_NGUYÊN_LỚN_2 {
    public static int[] minus(int[] A, int[] B, int n) {
        int[] C = new int[n];
        for (int i = n-1; i >= 0; i--) {
            if (A[i] < B[i]) {
                A[i-1]--;
                C[i] = A[i] - B[i] + 10;
            }
            else {
                C[i] = A[i] - B[i];
            }
        }
        return C;
    }

    public static int[] removeZero(int[] A) {
        for (int i = 0; i < A.length; i++) {
            if (A[i] == 0) {
                A[i] = -1;
            }
            else {
                break;
            }
        }
        return A;
    }

    public static boolean compare(int[] A , int[] B) {
        for (int i = 0; i < B.length; i++) {
            if (A[i] < B[i]) {
                return true;
            }
            else if (A[i] > B[i]) {
                return false;
            }
        }
        return false;
    }

    public static void func(Scanner scan) {
        String a = scan.nextLine().trim();
        String b = scan.nextLine().trim();

        int n = Math.max(a.length(), b.length());

        int[] A = new int[n];
        int[] B = new int[n];
        Arrays.fill(A, 0);
        Arrays.fill(B, 0);

        for (int i = n-a.length(); i < n; i++) {
            A[i] = a.charAt(i - (n-a.length())) - '0';
        }
        for (int i = n-b.length(); i < n; i++) {
            B[i] = b.charAt(i - (n-b.length())) - '0';
        }

        int[] C = new int[n];
        if (compare(A, B)) {
            C = minus(B, A, n);
            System.out.print('-');
        }
        else {
            C = minus(A, B, n);
        }

        C = removeZero(C);
        for (int i : C) {
            if (i != -1) {
                System.out.print(i);
            }
        }
        if (C[C.length-1] == -1) {
            System.out.println(0);
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}