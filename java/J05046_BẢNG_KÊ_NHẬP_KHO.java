import java.util.HashMap;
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

    @Override
    public String toString() {
        return String.format("%s %s %d %d", id, name, discount, payOut-discount);
    }
}

public class J05046_BẢNG_KÊ_NHẬP_KHO {
    public static void func(Scanner scan) {
        int n = scan.nextInt();

        Map<String,Integer> items = new HashMap<>();
        for (int i = 0; i < n; i++) {
            scan.nextLine();
            Item item = new Item(scan.nextLine(), scan.nextLong(), scan.nextLong());

            String id = item.takeId();
            items.merge(id, 1, Integer::sum);
            item.setId(String.format("%s%02d", id, items.get(id)));
            System.out.println(item);
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}