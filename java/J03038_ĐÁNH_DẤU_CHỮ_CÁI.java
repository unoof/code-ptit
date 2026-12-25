
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class J03038_ĐÁNH_DẤU_CHỮ_CÁI {
    public static void func(Scanner scan) {
        String s = scan.next();
        String[] ss = s.split("");
        Set<String> c = new HashSet<>();
        for (String string : ss) {
            c.add(string);
        }
        System.out.println(c.size());
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}