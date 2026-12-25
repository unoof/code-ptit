import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class J03020_TÌM_TỪ_THUẬN_NGHỊCH_DÀI_NHẤT {
    public static boolean checkRev(String s) {
        int i = 0;
        int j = s.length()-1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static void func(Scanner scan) {
        String s = "";
        while (scan.hasNext()) {
            s += scan.nextLine().trim() + " ";
        }
        String[] ss = s.split("\\s+");
        Map<String,Integer> map = new LinkedHashMap<>();

        for (String string : ss) {
            if (checkRev(string)) {
                map.putIfAbsent(string, 0);
                map.put(string, map.get(string)+1);
            }
        }
        
        int max_length = 0;
        for (Map.Entry<String,Integer> entry : map.entrySet()) {
            if (entry.getKey().length() > max_length) {
                max_length = entry.getKey().length();
            }
        }

        for (Map.Entry<String,Integer> entry : map.entrySet()) {
            if (entry.getKey().length() == max_length) {
                System.out.println(entry.getKey() + " " + entry.getValue());
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}