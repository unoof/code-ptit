import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class Student {
    int id;
    String name;
    float point;
    String ans;
    int rank;

    public Student(int id, String name, float point) {
        this.id = id;
        this.name = name;
        this.point = point;
        getAns();
    }

    private void getAns() {
        if (point >= 9) {
            this.ans = "Gioi";
        }
        else if (point >= 7) {
            this.ans = "Kha";
        }
        else if (point >= 5) {
            this.ans = "Trung Binh";
        }
        else {
            this.ans = "Yeu";
        }
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public int getId() {
        return id;
    }

    public float getpoint() {
        return point;
    }

    @Override
    public String toString() {
        return String.format("HS%02d %s %.1f %s %d", id, name, point, ans, rank);
    }
}

public class J05054_XẾP_HẠNG_HỌC_SINH {
    public static void func(Scanner scan) {
        int n = scan.nextInt();
        
        List<Student> students = new ArrayList<>();
        Float[] points = new Float[n];
        for (int i = 0; i < n; i++) {
            scan.nextLine();
            Student student = new Student(i+1, scan.nextLine(), scan.nextFloat());
            students.add(student);
            points[i] = student.getpoint();
        }
        Arrays.sort(points, Collections.reverseOrder());

        for (Student student : students) {
            for (int i = 0; i < points.length; i++) {
                if (student.getpoint() == points[i]) {
                    student.setRank(i+1);
                    System.out.println(student);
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