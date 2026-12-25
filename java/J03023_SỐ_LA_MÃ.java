import java.util.Scanner;

public class J03023_SỐ_LA_MÃ {
    public static void func(Scanner scan) {
        String s = scan.next();

        long total = 0;
        char last = '0';
        for (char c : s.toCharArray()) {
            if (c == 'M') {
                if (last == 'D') {
                    total -= 500*2;
                }
                else if (last == 'C') {
                    total -= 100*2;
                }
                total += 1000;
            }
            else if (c == 'D') {
                if (last == 'C') {
                    total -= 100*2;
                }
                total += 500;
            }
            else if (c == 'C') {
                if (last == 'L') {
                    total -= 50*2;
                }
                else if (last == 'X') {
                    total -= 10*2;
                }
                total += 100;
            }
            else if (c == 'L') {
                if (last == 'X') {
                    total -= 10*2;
                }
                total += 50;
            }
            else if (c == 'X') {
                if (last == 'V') {
                    total -= 5*2;
                }
                else if (last == 'I') {
                    total -= 1*2;
                }
                total += 10;
            }
            else if (c == 'V') {
                if (last == 'I') {
                    total -= 1*2;
                }
                total += 5;
            }
            else if (c == 'I') {
                total += 1;
            }
            last = c;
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