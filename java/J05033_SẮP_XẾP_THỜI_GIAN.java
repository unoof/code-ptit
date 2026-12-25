import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class Time {
    int[] time;
    public Time(int hour, int min, int sec) {
        this.time = new int[]{hour, min, sec};
    }

    public int[] getTime() {
        return time;
    }

    public static void order(List<Time> times) {
        Collections.sort(times, new Comparator<Time>() {
            @Override 
            public int compare(Time t1, Time t2) {
                int[] time1 = t1.getTime();
                int[] time2 = t2.getTime();

                if (time1[0] == time2[0]) {
                    if (time1[1] == time2[1]) {
                        return Integer.compare(time1[2], time2[2]);
                    }
                    return Integer.compare(time1[1], time2[1]);
                }
                return Integer.compare(time1[0], time2[0]);
            }
        });
    }

    @Override 
    public String toString() {
        return String.format("%d %d %d", time[0], time[1], time[2]);
    }
}

public class J05033_SẮP_XẾP_THỜI_GIAN {
    public static void func(Scanner scan) {
        int n = scan.nextInt();
        
        List<Time> times = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            Time time = new Time(scan.nextInt(), scan.nextInt(), scan.nextInt());
            times.add(time);
        }
        Time.order(times);
        
        for (Time time : times) {
            System.out.println(time);
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}