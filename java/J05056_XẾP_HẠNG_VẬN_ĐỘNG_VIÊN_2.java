import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class Participate {
    String id;
    String name;
    formatTime totalTime;
    int[] birthDate;
    formatTime bonus;
    formatTime newTotal;
    int rank;
    
    public Participate(int id, String name, String birth, String start, String end) {
        this.id = String.format("VDV%02d", id);
        this.name = name;
        this.birthDate = takeBirth(birth);
        formatTime startT = new formatTime(start);
        formatTime endT = new formatTime(end);
        this.totalTime = formatTime.takeTotal(startT, endT);
        takeBonus();
        this.newTotal = formatTime.takeTotal(bonus, totalTime);
    }

    private int[] takeBirth(String s) {
        String[] temp = s.split("/");
        int[] ans = new int[]{Integer.valueOf(temp[0]), Integer.valueOf(temp[1]), Integer.valueOf(temp[2])};
        return ans;
    }

    public formatTime getNewTotal() {
        return newTotal;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }
    
    private void takeBonus() {
        int temp = 2021-birthDate[2];
        this.bonus = new formatTime(0, 0, 0);
        if (temp >= 32) {
            this.bonus = new formatTime(0, 0, 3);
        }
        else if (temp >= 25) {
            this.bonus = new formatTime(0, 0, 2);
        }
        else if (temp >= 18) {
            this.bonus = new formatTime(0, 0, 1);
        }
    }

    public static void order(List<Participate> participates) {
        Collections.sort(participates, new Comparator<Participate>() {
            @Override 
            public int compare(Participate p1, Participate p2) {
                formatTime t1 = p1.getNewTotal();
                formatTime t2 = p2.getNewTotal();

                return formatTime.compare(t1, t2);
            }
        });
    }

    @Override 
    public String toString() {
        return String.format("%s %s %s %s %s %d", id, name, totalTime, bonus, newTotal, rank);
    }
}

class formatTime {
    int hour;
    int mins;
    int secs;
    
    public formatTime(int[] Time) {
        this.hour = Time[0];
        this.mins = Time[1];
        this.secs = Time[2];
        format();
    }

    public formatTime(int hour, int mins, int secs) {
        this.hour = hour;
        this.mins = mins;
        this.secs = secs;
        format();
    }

    public formatTime(String s) {
        String[] temp = s.split(":");
        this.hour = Integer.valueOf(temp[0]);
        this.mins = Integer.valueOf(temp[1]);
        this.secs = Integer.valueOf(temp[2]);
        format();
    }

    public static formatTime takeTotal(formatTime start, formatTime end) {
        return new formatTime(end.hour-start.hour-1, end.mins-start.mins+59, end.secs-start.secs+60);
    }

    private void format() {
        while (secs >= 60) {
            this.secs -= 60;
            this.mins += 1;
        }
        while (mins >= 60) {
            this.mins -= 60;
            this.hour += 1;
        }
    }

    public int getHour() {
        return hour;
    }

    public int getMins() {
        return mins;
    }

    public int getSecs() {
        return secs;
    }

    public static boolean same(formatTime t1, formatTime t2) {
        if (t1.hour == t2.hour && t1.mins == t2.mins && t1.secs == t2.secs) {
            return true;
        }
        return false;
    }

    public static int compare(formatTime f1, formatTime f2) {
        int h1 = f1.getHour();
        int h2 = f2.getHour();

        if (h1 == h2) {
            int m1 = f1.getMins();
            int m2 = f2.getMins();

            if (m1 == m2) {
                int s1 = f1.getSecs();
                int s2 = f2.getSecs();

                return Integer.compare(s1, s2);
            }
            return Integer.compare(m1, m2);
        }
        return Integer.compare(h1, h2);
    }

    public static void order(List<formatTime> formatTimes) {
        Collections.sort(formatTimes, new Comparator<formatTime>() {
            @Override 
            public int compare(formatTime f1, formatTime f2) {
                int h1 = f1.getHour();
                int h2 = f2.getHour();
        
                if (h1 == h2) {
                    int m1 = f1.getMins();
                    int m2 = f2.getMins();
        
                    if (m1 == m2) {
                        int s1 = f1.getSecs();
                        int s2 = f2.getSecs();
        
                        return Integer.compare(s1, s2);
                    }
                    return Integer.compare(m1, m2);
                }
                return Integer.compare(h1, h2);
            }
        });
    }

    @Override 
    public String toString() {
        return String.format("%02d:%02d:%02d", hour, mins, secs);
    }
}

public class J05056_XẾP_HẠNG_VẬN_ĐỘNG_VIÊN_2 {
    public static void func(Scanner scan) {
        int n = scan.nextInt();

        List<formatTime> formatTimes = new ArrayList<>();
        List<Participate> participates = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            scan.nextLine();
            Participate participate = new Participate(i+1, scan.nextLine(), scan.next(), scan.next(), scan.next());
            formatTimes.add(participate.getNewTotal());
            participates.add(participate);
        }
        Participate.order(participates);
        formatTime.order(formatTimes);

        for (Participate participate : participates) {
            for (int i = 0; i < n; i++) {
                if (formatTime.same(participate.getNewTotal(), formatTimes.get(i))) {
                    participate.setRank(i+1);
                    System.out.println(participate);
                    break;
                }
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}