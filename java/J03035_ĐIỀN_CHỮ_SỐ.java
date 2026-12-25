import java.util.Scanner;

public class J03035_ĐIỀN_CHỮ_SỐ {
    public static void func(Scanner scan) {
        String[] A = scan.nextLine().split("");
        String[] B = scan.nextLine().split("");
        
        int totalQ = 0;
        for (String string : A) {
            if (string.equals("?")) {
                totalQ++;
            }
        }

        long total = 0;
        int seenQ = 0;
        for (int i = 0; i < B.length; i++) {
            if (A[i].equals("?")) {
                int remain = totalQ-seenQ-1;
                seenQ++;
                total += (9-Integer.valueOf(B[i]))*(long) Math.pow(10, remain);
            }
            else {
                int cmp = A[i].compareTo(B[i]);
                if (cmp > 0) {
                    int remain = totalQ-seenQ;
                    total += (long) Math.pow(10, remain);
                    break;
                }
                else if (cmp < 0) {
                    break;
                }
            }
        }
        System.out.println(total);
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