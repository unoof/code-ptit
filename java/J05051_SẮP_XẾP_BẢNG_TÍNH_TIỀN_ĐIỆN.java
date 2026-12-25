import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class Customer {
    String id;
    String name;
    int oldE;
    int newE;
    int mul;
    long money;
    long more;
    long realCost;

    public Customer(int id, String name, int oldE, int newE) {
        this.id = String.format("KH%02d", id);
        this.name = name;
        this.oldE = oldE;
        this.newE = newE;
        takeMul();
        takeMoney();
        takeMore();
    }

    private void takeMul() {
        if (name.equals("KD")) {
            this.mul = 3;
        }
        else if (name.equals("NN")) {
            this.mul = 5;
        }
        else if (name.equals("TT")) {
            this.mul = 4;
        }
        else if (name.equals("CN")) {
            this.mul = 2;
        }
    }

    private void takeMoney() {
        this.money = (long) (newE-oldE)*mul*550;
    }

    private void takeMore() {
        int temp = newE-oldE;
        if (temp > 100) {
            this.more = money;
        }
        else if (temp >= 50) {
            this.more = Math.round(money*0.35+0.1);
        }
        else {
            this.more = 0;
        }
    }

    public long getTotal() {
        return money+more;
    }

    public static void order(List<Customer> customers) {
        Collections.sort(customers, new Comparator<Customer>() {
            @Override 
            public int compare(Customer c1, Customer c2) {
                long m1 = c1.getTotal();
                long m2 = c2.getTotal();

                return Long.compare(m2, m1);
            }
        });
    }

    @Override 
    public String toString() {
        return String.format("%s %d %d %d %d", id, mul, money, more, money+more);
    }
}

public class J05051_SẮP_XẾP_BẢNG_TÍNH_TIỀN_ĐIỆN {
    public static void func(Scanner scan) {
        int n = scan.nextInt();

        List<Customer> customers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            Customer customer = new Customer(i+1, scan.next(), scan.nextInt(), scan.nextInt());
            customers.add(customer);
        }
        Customer.order(customers);

        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}