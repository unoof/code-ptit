import java.util.Scanner;

public class J03022_XỬ_LÝ_VĂN_BẢN {
    public static String first(String s) {
        String temp = "";
        temp += Character.toUpperCase(s.charAt(0));
        for (int i = 1; i < s.length(); i++) {
            temp += Character.toLowerCase(s.charAt(i));
        }
        return temp;
    }

    public static String other(String s) {
        String temp = "";
        for (char C : s.toCharArray()) {
            temp += Character.toLowerCase(C);
        }
        return temp;
    }

    public static void func(Scanner scan) {
        String s = "";
        while (scan.hasNextLine()) {
            s += " " + scan.nextLine();
        }
        String[] sentence = s.split("[.?!]");
        
        for (String string : sentence) {
            String[] temp = string.trim().split("\\s+");
            System.out.print(first(temp[0]) + " ");
            for (int i = 1; i < temp.length; i++) {
                System.out.print(other(temp[i]) + " ");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}