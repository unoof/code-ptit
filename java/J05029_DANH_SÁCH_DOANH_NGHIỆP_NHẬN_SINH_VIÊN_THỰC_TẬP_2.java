import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class Enterprise {
    String id;
    String name;
    int maxCap;

    public Enterprise(String id, String name, int maxCap) {
        this.id = id;
        this.name = name;
        this.maxCap = maxCap;
    }

    public int getMaxCap() {
        return maxCap;
    }

    public String getId() {
        return id;
    }

    public static void order(List<Enterprise> enterprises) {
        Collections.sort(enterprises, new Comparator<Enterprise>() {
            @Override 
            public int compare(Enterprise e1, Enterprise e2) {
                int max1 = e1.getMaxCap();
                int max2 = e2.getMaxCap();

                if (max1 == max2) {
                    String id1 = e1.getId();
                    String id2 = e2.getId();

                    return id1.compareTo(id2);
                }
                return Integer.compare(max2, max1);
            }
        });
    }

    @Override 
    public String toString() {
        return String.format("%s %s %s", id, name, maxCap);
    }
}

public class J05029_DANH_SÁCH_DOANH_NGHIỆP_NHẬN_SINH_VIÊN_THỰC_TẬP_2 {
    public static void func(Scanner scan) {
        int n = scan.nextInt();
        scan.nextLine();

        List<Enterprise> enterprises = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            Enterprise enterprise = new Enterprise(scan.nextLine(), scan.nextLine(), Integer.valueOf(scan.nextLine()));
            enterprises.add(enterprise);
        }
        Enterprise.order(enterprises);

        int k = scan.nextInt();
        
        for (int i = 0; i < k; i++) {
            int min = scan.nextInt();
            int max = scan.nextInt();
            System.out.printf("DANH SACH DOANH NGHIEP NHAN TU %d DEN %d SINH VIEN:\n", min, max);
            for (Enterprise enterprise : enterprises) {
                if (enterprise.getMaxCap() >= min && enterprise.getMaxCap() <= max) {
                    System.out.println(enterprise);
                }
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}