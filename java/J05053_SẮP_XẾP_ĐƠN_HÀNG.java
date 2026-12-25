import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class Item {
    String id;
    String name;
    String stt;
    char type;
    long quantity;
    long each;
    long money;
    long discount;

    public Item(String name, String id, long each, long quantity) {
        this.name = name;
        this.id = id;
        this.each = each;
        this.quantity = quantity;
        takeType();
        takeStt();
        takeMoney();
        takeDis();
    }

    private void takeType() {
        this.type = id.charAt(4);
    }

    private void takeDis() {
        if (type == '1') {
            this.discount = Math.round(0.5*money);
        }
        else {
            this.discount = Math.round(0.3*money);
        }
    }

    private void takeMoney() {
        this.money = quantity*each;
    }

    private void takeStt() {
        this.stt = id.substring(1, 4);
    }

    public int getStt() {
        return Integer.valueOf(stt);
    }

    public static void order(List<Item> items) {
        Collections.sort(items, new Comparator<Item>() {
            @Override 
            public int compare(Item i1, Item i2) {
                int s1 = i1.getStt();
                int s2 = i2.getStt();

                return Integer.compare(s1, s2);
            }
        });
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %d %d", name, id, stt, discount, money-discount);
    }
}

public class J05053_SẮP_XẾP_ĐƠN_HÀNG {
    public static void func(Scanner scan) {
        int n = scan.nextInt();

        List<Item> items = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            scan.nextLine();
            Item item = new Item(scan.nextLine(), scan.next(), scan.nextLong(), scan.nextLong());
            items.add(item);
        }
        Item.order(items);

        for (Item item : items) {
            System.out.println(item);
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}