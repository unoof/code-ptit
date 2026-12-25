import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class nhanVien {
    String id;
    String name;
    int salary;
    int time;
    String role;
    int payOut = 0;
    int support = 0;

    public nhanVien(int id, String name, int salary, int time, String role) {
        this.id = String.format("NV%02d", id);
        this.name = name;
        this.salary = salary;
        this.time = time;
        this.role = role;
        base();
        this.payOut = this.salary*this.time;
    }

    private void base() {
        switch (this.role) {
            case "GD":
                this.support += 250000;
                break;
            case "PGD":
                this.support += 200000;
                break;
            case "TP":
                this.support += 180000;
                break;
            default:
                this.support += 150000;
                break;
        }
    }

    private int gift() {
        if (this.time >= 25) {
            return this.payOut/5;
        }
        else if (this.time >= 22) {
            return this.payOut/10;
        }
        return 0;
    }

    public int getTotal() {
        return payOut+gift()+support;
    }

    public static void order(List<nhanVien> nhanViens) {
        Collections.sort(nhanViens, new Comparator<nhanVien>() {
            @Override 
            public int compare(nhanVien n1, nhanVien n2) {
                int total1 = n1.getTotal();
                int total2 = n2.getTotal();

                return Integer.compare(total2, total1);
            }
        });
    }

    @Override
    public String toString() {
        return String.format("%s %s %d %d %d %d", this.id, this.name, this.payOut, gift(), this.support, this.payOut+gift()+this.support);
    }
}

public class J05041_SẮP_XẾP_BẢNG_TÍNH_CÔNG {
    public static void func(Scanner scan) {
        int n = scan.nextInt();
        
        List<nhanVien> nhanViens = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            scan.nextLine();
            nhanVien nv = new nhanVien(i+1, scan.nextLine(), scan.nextInt(), scan.nextInt(), scan.next());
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