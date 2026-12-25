import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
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
        takeChar();
        takeEach();
        takeOut();
        takeTotal();
        takeTax();
    }

    private void takeChar() {
        this.first = id.charAt(0);
        this.last = id.charAt(id.length()-1);
    }

    private void takeOut() {
        if (first == 'A') {
            this.out = Math.round(in*0.6);
        }
        else {
            this.out = Math.round(in*0.7);
        }
    }

    private void takeEach() {
        if (last == 'Y') {
            this.each = 110000;
        }
        else {
            this.each = 135000;
        }
    }

    private void takeTotal() {
        this.total = out*each;
    }

    private void takeTax() {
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

    public String getFirst() {
        return String.valueOf(first);
    }

    public long getTax() {
        return tax;
    }

    public static void order(List<Item> items) {
        Collections.sort(items, new Comparator<Item>() {
            @Override 
            public int compare(Item i1, Item i2) {
                long t1 = i1.getTax();
                long t2 = i2.getTax();

                return Long.compare(t2, t1);
            }
        });
    }

    @Override 
    public String toString() {
        return String.format("%s %d %d %d %d %d", id, in, out, each, total, tax);
    }
}

public class J05049_LIỆT_KÊ_NHẬP_XUẤT_HÀNG_THEO_NHÓM {
    public static void func(Scanner scan) {
        int n = scan.nextInt();

        List<Item> items = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            scan.nextLine();
            Item item = new Item(scan.nextLine(), scan.nextLong());
            items.add(item);
        }
        Item.order(items);

        String k = scan.next();
        for (Item item : items) {
            if (k.equals(item.getFirst())) {
                System.out.println(item);
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}