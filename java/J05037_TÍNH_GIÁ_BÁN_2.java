import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class sellCount {
    int id;
    String name;
    String type;
    long raw;
    long total;
    long totalRaw;
    long sell;

    public sellCount(int id, String name, String type, long cost, long mul) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.raw = cost*mul;
        this.total = mul;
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
        this.sell = Math.round(totalRaw*1.02)/total;

        if (sell > Math.round(sell/100)*100) {
            this.sell = Math.round(sell/100)*100 + 100;
        }
    }

    public long getSell() {
        return sell;
    }

    public static void order(List<sellCount> sellCounts) {
        Collections.sort(sellCounts, new Comparator<sellCount>() {
            @Override 
            public int compare(sellCount s1, sellCount s2) {
                long sell1 = s1.getSell();
                long sell2 = s2.getSell();

                return Long.compare(sell2, sell1);
            }
        });
    }

    @Override 
    public String toString() {
        return String.format("MH%02d %s %s %d %d %d", id, name, type, findShip(), totalRaw, sell);
    }
}

public class J05037_TÍNH_GIÁ_BÁN_2 {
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

        List<sellCount> sellCounts = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            sellCount sell = new sellCount(i+1, scan.next(), scan.next(), scan.nextLong(), scan.nextLong());
            sellCounts.add(sell);
        }
        sellCount.order(sellCounts);

        for (sellCount sellCount : sellCounts) {
            System.out.println(sellCount);
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}