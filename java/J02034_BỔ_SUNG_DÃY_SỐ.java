import java.util.Scanner;

public class J02034_BỔ_SUNG_DÃY_SỐ {
    public static void func(Scanner scan) {
        int n = scan.nextInt();
        int[] A = new int[n];
        boolean check = true;
        for (int i = 0; i < A.length; i++) {
            A[i] = scan.nextInt();
        }

        if (A[0] != 1) {
            int temp = 0;
            while (temp+1 != A[0]) {
                temp++;
                System.out.println(temp);
                check = false;
            }
        }

        for (int i = 0; i < A.length-1; i++) {
            int temp = A[i];
            while (temp+1 != A[i+1]) {
                temp++;
                System.out.println(temp);
                check = false;
            }
        }

        if (check) {
            System.out.println("Excellent!");
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}