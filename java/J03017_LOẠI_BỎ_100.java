import java.util.Scanner;
import java.util.Stack;

public class J03017_LOẠI_BỎ_100 {
    public static void func(Scanner scan) {
        String s = scan.next();

        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            if (st.size() < 2) st.push(i);
            else {
                if (s.charAt(i) == '0' && s.charAt(st.lastElement()) == '0' && s.charAt(st.elementAt(st.size()-2)) == '1') {
                    st.pop();
                    st.pop();
                }
                else {
                    st.add(i);
                }
            }
        }

        int ans = 0;
        for (int i = 1; i < st.size(); i++) {
            if (st.elementAt(i) - st.elementAt(i-1) > ans) {
                ans = Math.max(ans, st.elementAt(i) - st.elementAt(i-1) - 1);
            }
        }
        if (st.isEmpty()) {
            ans = s.length();
        }
        else {
            ans = Math.max(ans, st.elementAt(0));
            ans = Math.max(ans, s.length() - st.lastElement()-1);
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