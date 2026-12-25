import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class nhanVien {
    String id;
    String name;
    int time;
    String role;
    int payOut = 0;
    int support = 0;

    public nhanVien(int id, String name, String role, int salary, int time) {
        this.id = String.format("NV%02d", id);
        this.name = name;
        this.time = time;
        this.role = role;
        base();
        this.payOut = salary*this.time;
    }

    private void base() {
        switch (this.role) {
            case "GD":
                this.support += 500;
                break;
            case "PGD":
                this.support += 400;
                break;
            case "TP":
                this.support += 300;
                break;
            case "KT":
                this.support += 250;
                break;
            default:
                this.support += 100;
                break;
        }
    }

    private int takeSoon() {
        int temp = Math.round(((float) (payOut*2/3))/1000)*1000;
        return temp > 25000 ? 25000 : temp;
    }

    public String getRole() {
        return role;
    }

    public int getPayOut() {
        return payOut+support;
    }

    public static void order(List<nhanVien> nhanViens) {
        Collections.sort(nhanViens, new Comparator<nhanVien>() {
            @Override 
            public int compare(nhanVien n1, nhanVien n2) {
                int p1 = n1.getPayOut();
                int p2 = n2.getPayOut();

                return Integer.compare(p2, p1);
            }
        });
    }

    @Override
    public String toString() {
        return String.format("%s %s %d %d %d %d", id, name, support, payOut, takeSoon(), payOut-takeSoon()+support);
    }
}

public class J05045_SẮP_XẾP_NHÂN_VIÊN_THEO_THU_NHẬP {
    public static void func(Scanner scan) {
        int n = scan.nextInt();
        
        List<nhanVien> nhanViens = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            scan.nextLine();
            nhanVien nv = new nhanVien(i+1, scan.nextLine(), scan.next(), scan.nextInt(), scan.nextInt());
            nhanViens.add(nv);
        }
        nhanVien.order(nhanViens);

        for (nhanVien nhanVien : nhanViens) {
            System.out.println(nhanVien);
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}