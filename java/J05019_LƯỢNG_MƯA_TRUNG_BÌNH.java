import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

class RainArea {
    String id;
    String name;
    int totalWater = 0;
    float totalMin = 0;
    float average;

    public RainArea(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = String.format("T%02d", id);
    }

    public void addNew(String start, String end, int total) {
        this.totalMin += takeDuration(start, end);
        this.totalWater += total;
    }

    public void calc() {
        this.average = totalWater/totalMin;
    }

    private int[] takeTime(String time) {
        String[] temp = time.split(":");
        return new int[]{Integer.valueOf(temp[0]), Integer.valueOf(temp[1])};
    }

    private float takeDuration(String start, String end) {
        int[] startT = takeTime(start);
        int[] endT = takeTime(end);
        return (endT[0]-startT[0]) + ((float) (endT[1]-startT[1]))/60;
    }

    @Override 
    public String toString() {
        return String.format("%s %s %.2f", id, name, average);
    }
}

public class J05019_LƯỢNG_MƯA_TRUNG_BÌNH {
    public static void func(Scanner scan) {
        int n = scan.nextInt();

        Map<String,RainArea> rainMap = new LinkedHashMap<>();
        for (int i = 0; i < n; i++) {
            scan.nextLine();
            String name = scan.nextLine();
            String start = scan.next();
            String end = scan.next();
            int water = scan.nextInt();
            
            RainArea area = rainMap.computeIfAbsent(name, RainArea::new);
            area.addNew(start, end, water);
        }
        
        int count = 1;
        for (RainArea area : rainMap.values()) {
            area.setId(count++);
            area.calc();
            System.out.println(area);
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}