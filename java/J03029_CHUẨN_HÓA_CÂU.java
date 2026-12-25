import java.util.Scanner;

public class J03029_CHUẨN_HÓA_CÂU {
    public static String fixFirst(String s) {
        return Character.toUpperCase(s.charAt(0)) + fixToLower(s.substring(1));
    }

    public static String fixToLower(String s) {
        String temp = "";
        for (char c : s.toCharArray()) {
            temp += Character.toLowerCase(c);
        }
        return temp;
    }
    public static void func(Scanner scan) {
        while (scan.hasNext()) {
            String s = scan.nextLine().trim();
            String[] ss = s.split("\\s+");
            StringBuilder sb = new StringBuilder();

            sb.append(fixFirst(ss[0]));
            for (int i = 1; i < ss.length; i++) {
                if (ss[i].length() <= 1) {
                    sb.append(fixToLower(ss[i]));
                    continue;
                }
                sb.append(" "+fixToLower(ss[i]));
            }

            if (sb.charAt(sb.length()-1) != '.' && sb.charAt(sb.length()-1) != '!' && sb.charAt(sb.length()-1) != '?') {
                sb.append('.');
            }
            System.out.println(sb);
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}