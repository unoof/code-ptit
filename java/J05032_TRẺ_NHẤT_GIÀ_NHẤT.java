import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class People {
    String name;
    int[] birth;

    public People(String name, String birth) {
        this.name = name;
        fixBirth(birth);
    }

    private void fixBirth(String birth) {
        String[] temp = birth.split("/");
        this.birth = new int[3];

        for (int i = 0; i < 3; i++) {
            this.birth[i] = Integer.valueOf(temp[i]);
        }
    }

    public int[] getBirth() {
        return birth;
    }

    public static void order(List<People> peoples) {
        Collections.sort(peoples, new Comparator<People>() {
            @Override 
            public int compare(People p1, People p2) {
                int[] b1 = p1.getBirth();
                int[] b2 = p2.getBirth();

                if (b1[2] == b2[2]) {
                    if (b1[1] == b2[1]) {
                        return Integer.compare(b1[0], b2[0]);
                    }
                    return Integer.compare(b1[1], b2[1]);
                }
                return Integer.compare(b1[2], b2[2]);
            }
        });
    }

    @Override
    public String toString() {
        return name;
    }
}

public class J05032_TRẺ_NHẤT_GIÀ_NHẤT {
    public static void func(Scanner scan) {
        int n = scan.nextInt();
        
        List<People> peoples = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            People people = new People(scan.next(), scan.next());
            peoples.add(people);
        }
        People.order(peoples);

        System.out.println(peoples.get(n-1));
        System.out.println(peoples.get(0));
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}