import java.util.Scanner;

public class J03024_SỐ_ƯU_THẾ {
    public static void func(Scanner scan) {
        String s = scan.next();

        int count = 0;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                if ((c-'0')%2 == 0) {
                    count++;
                }
                else {
                    count--;
                }
            }
            else {
                System.out.println("INVALID");
                return;
            }
        }

        System.out.println(count > 0 && s.length()%2 == 0 ? "YES" : "NO");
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