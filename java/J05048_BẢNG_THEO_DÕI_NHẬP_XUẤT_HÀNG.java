import java.util.Scanner;

class Item {
    String id;
    long in;
    long out;
    long each;
    long total;
    long tax;
    char first;
    char last;

    public Item(String id, long in) {
        this.id = id;
        this.in = in;
        getChar();
        getEach();
        getOut();
        getTotal();
        getTax();
    }

    private void getChar() {
        this.first = id.charAt(0);
        this.last = id.charAt(id.length()-1);
    }

    private void getOut() {
        if (first == 'A') {
            this.out = Math.round(in*0.6);
        }
        else {
            this.out = Math.round(in*0.7);
        }
    }

    private void getEach() {
        if (last == 'Y') {
            this.each = 110000;
        }
        else {
            this.each = 135000;
        }
    }

    private void getTotal() {
        this.total = out*each;
    }

    private void getTax() {
        if (first == 'A') {
            if (last == 'Y') {
                this.tax = Math.round(total*0.08);
            }
            else {
                this.tax = Math.round(total*0.11);
            }
        }
        else {
            if (last == 'Y') {
                this.tax = Math.round(total*0.17);
            }
            else {
                this.tax = Math.round(total*0.22);
            }
        }
    }

    @Override 
    public String toString() {
        return String.format("%s %d %d %d %d %d", id, in, out, each, total, tax);
    }
}

public class J05048_BẢNG_THEO_DÕI_NHẬP_XUẤT_HÀNG {
    public static void func(Scanner scan) {
        int n = scan.nextInt();

        for (int i = 0; i < n; i++) {
            scan.nextLine();
            Item item = new Item(scan.nextLine(), scan.nextLong());
            System.out.println(item);
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}