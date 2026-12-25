import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class Item {
    String id;
    String name;
    long quantity;
    long each;
    long payOut;
    long discount;

    public Item(String name, long quantity, long each) {
        this.name = name;
        this.quantity = quantity;
        this.each = each;
        this.payOut = quantity*each;
        discount();
    }

    public String takeId() {
        String[] temp = name.split(" ");
        return String.valueOf(Character.toUpperCase(temp[0].charAt(0))) + Character.toUpperCase(temp[1].charAt(0));
    }

    public void setId(String id) {
        this.id = id;
    }

    public void discount() {
        if (quantity > 10) {
            this.discount = Math.round(payOut*0.05);
        }
        else if (quantity >= 8) {
            this.discount = Math.round(payOut*0.02);
        }
        else if (quantity >= 5) {
            this.discount = Math.round(payOut*0.01);
        }
        else {
            this.discount = 0;
        }
    }

    public long getDiscount() {
        return discount;
    }

    public static void order(List<Item> items) {
        Collections.sort(items, new Comparator<Item>() {
            @Override 
            public int compare(Item i1, Item i2) {
                long d1 = i1.getDiscount();
                long d2 = i2.getDiscount();

                return Long.compare(d2, d1);
            }
        });
    }

    @Override
    public String toString() {
        return String.format("%s %s %d %d", id, name, discount, payOut-discount);
    }
}

public class J05047_BẢNG_KÊ_NHẬP_KHO_SẮP_XẾP_THEO_CHIẾT_KHẤU {
    public static void func(Scanner scan) {
        int n = scan.nextInt();

        Map<String,Integer> items = new HashMap<>();
        List<Item> itemss = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            scan.nextLine();
            Item item = new Item(scan.nextLine(), scan.nextLong(), scan.nextLong());

            String id = item.takeId();
            items.merge(id, 1, Integer::sum);
            item.setId(String.format("%s%02d", id, items.get(id)));

            itemss.add(item);
        }
        Item.order(itemss);

        for (Item item : itemss) {
            System.out.println(item);
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}