import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class J03021_ĐIỆN_THOẠI_CỤC_GẠCH {
    public static void func(Scanner scan) {
        int[] A = new int[]{2, 5, 8, 11, 14, 18, 21, 25};

        String s = scan.next().toLowerCase();
        List<Integer> ans = new ArrayList<>();

        for (char C : s.toCharArray()) {
            int temp = C - 'a';
            for (int i = 0; i < A.length; i++) {
                if (temp <= A[i]) {
                    ans.add(i);
                    break;
                }
            }
        }

        int i = 0;
        int j = ans.size()-1;
        while (i < j) {
            if (ans.get(i) != ans.get(j)) {
                System.out.println("NO");
                return;
            }
            i++;
            j--;
        }
        System.out.println("YES");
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