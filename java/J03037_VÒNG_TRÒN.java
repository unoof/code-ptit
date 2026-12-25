import java.util.Arrays;
import java.util.Scanner;

public class J03037_VÒNG_TRÒN {
    public static boolean check(String s, char target) {
        for (char c : s.toCharArray()) {
            if (c == target) {
                return true;
            }
        }
        return false;
    }

    public static void func(Scanner scan) {
        String s = scan.next();
        String[] ss = s.split("");
        int[][] alpha = new int[26][2];
        String[] check = new String[26];
        
        for (int[] row : alpha) {
            Arrays.fill(row, -1);
        }

        for (int i = 0; i < ss.length; i++) {
            int temp = Integer.valueOf(ss[i].charAt(0)-'A');
            if (alpha[temp][0] != -1) {
                alpha[temp][1] = i;
            }
            else {
                alpha[temp][0] = i;
            }
        }

        for (int i = 0; i < 26; i++) {
            check[i] = s.substring(alpha[i][0]+1, alpha[i][1]);
        }

        int count = 0;
        for (int i = 0; i < 26; i++) {
            for (char temp : check[i].toCharArray()) {
                if (temp > 'A' + i) {
                    if (check(check[temp-'A'], (char) ('A'+i))) count++;
                }
            }
        }

        System.out.println(count);
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}