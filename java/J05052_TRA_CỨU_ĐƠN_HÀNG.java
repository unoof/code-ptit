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

    @Override
    public String toString() {
        return String.format("%s %s %s %d %d", name, id, stt, discount, money-discount);
    }
}

public class J05052_TRA_CỨU_ĐƠN_HÀNG {
    public static void func(Scanner scan) {
        int n = scan.nextInt();

        for (int i = 0; i < n; i++) {
            scan.nextLine();
            Item item = new Item(scan.nextLine(), scan.next(), scan.nextLong(), scan.nextLong());
            System.out.println(item);
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}