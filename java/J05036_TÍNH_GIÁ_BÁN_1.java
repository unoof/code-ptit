import java.util.Scanner;

class sellCount {
    int id;
    String name;
    String type;
    long raw;
    long totalRaw;
    long sell;

    public sellCount(int id, String name, String type, long cost, long mul) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.raw = cost*mul;
        findTotal();
        findSell();
    }

    private long findShip() {
        return Math.round(raw*0.05);
    }

    private void findTotal() {
        this.totalRaw = Math.round(raw + findShip());
    }

    private void findSell() {
        this.sell = Math.round(totalRaw*1.02);
    }

    @Override 
    public String toString() {
        return String.format("MH%02d %s %s %d %d %d", id, name, type, findShip(), totalRaw, sell);
    }
}

public class J05036_TÍNH_GIÁ_BÁN_1 {
    public static String fix(String s) {
        String temp = "";
        for (char iterable : s.toCharArray()) {
            temp += Character.toUpperCase(iterable);
        }
        return temp;
    }

    public static void func(Scanner scan) {
        int n = scan.nextInt();
        scan.nextLine();

        for (int i = 0; i < n; i++) {
            sellCount sell = new sellCount(i+1, scan.next(), scan.next(), scan.nextLong(), scan.nextLong());

            System.out.println(sell);
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}