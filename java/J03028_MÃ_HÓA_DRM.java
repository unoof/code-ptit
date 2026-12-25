import java.util.Scanner;

public class J03028_MÃ_HÓA_DRM {
    public static String rotate(String s) {
        int total = 0;
        for (char c : s.toCharArray()) {
            total += c-'A';
        }

        String temp = "";
        for (char c : s.toCharArray()) {
            temp += (char) (((c-'A')+total)%26+'A');
        }
        return temp;
    }

    public static void func(Scanner scan) {
        String s = scan.next();
        String s1 = s.substring(0, s.length()/2);
        String s2 = s.substring(s.length()/2);

        s1 = rotate(s1);
        s2 = rotate(s2);
        String ans = "";
        for (int i = 0; i < s1.length(); i++) {
            ans += (char) ((s1.charAt(i)+s2.charAt(i)-2*'A')%26+'A');
        }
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