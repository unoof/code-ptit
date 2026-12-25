import java.util.Scanner;

public class J03031_XÂU_ĐẦY_ĐỦ {
    public static void func(Scanner scan) {
        String s = scan.next();
        int n = scan.nextInt();

        int[] A = new int[26];
        for (char c : s.toCharArray()) {
            A[c-'a']++;
        }

        int count = 0;
        for (int i : A) {
            if (i == 0) {
                count++;
            }
        }

        System.out.println(n >= count && s.length() >= 26 ? "YES" : "NO");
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