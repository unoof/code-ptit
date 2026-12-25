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
        return this.payOut+gift()+this.support;
    }

    @Override
    public String toString() {
        return String.format("%s %s %d %d %d %d", this.id, this.name, this.payOut, gift(), this.support, this.payOut+gift()+this.support);
    }
}

public class J05038_BẢNG_KÊ_TIỀN_LƯƠNG {
    public static void func(Scanner scan) {
        int n = scan.nextInt();
        long total = 0;
        
        for (int i = 0; i < n; i++) {
            scan.nextLine();
            nhanVien nv = new nhanVien(i+1, scan.nextLine(), scan.nextInt(), scan.nextInt(), scan.next());
            System.out.println(nv);
            total += nv.getTotal();
        }
        System.out.printf("Tong chi phi tien luong: %d", total);
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}