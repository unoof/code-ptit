import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class Student {
    int id;
    String name;
    float[] point;
    float realPoint;
    String ans;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void setPoint(float[] point) {
        this.point = point;
        getPoint();
        getAns();
    }

    private void getPoint() {
        float total = (point[0] + point[1])*2;

        for (int i = 2; i < point.length; i++) {
            total += point[i];
        }
        this.realPoint = (float) Math.round(((total/12)+0.01)*10)/10;
    }

    private void getAns() {
        if (realPoint >= 9) {
            this.ans = "XUAT SAC";
        }
        else if (realPoint >= 8) {
            this.ans = "GIOI";
        }
        else if (realPoint >= 7) {
            this.ans = "KHA";
        }
        else if (realPoint >= 5) {
            this.ans = "TB";
        }
        else {
            this.ans = "YEU";
        }
    }

    public int getId() {
        return id;
    }

    public float getRealPoint() {
        return realPoint;
    }

    public static void order(List<Student> students) {
        Collections.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student stu1, Student stu2) {
                float p1 = stu1.getRealPoint();
                float p2 = stu2.getRealPoint();

                if (p1 == p2) {
                    int id1 = stu1.getId();
                    int id2 = stu2.getId();

                    return Integer.compare(id1, id2);
                }
                return Float.compare(p2, p1);
            }
        });
    }

    @Override
    public String toString() {
        return String.format("HS%02d %s %.1f %s", id, name, realPoint, ans);
    }
}

public class J05018_BẢNG_ĐIỂM_HỌC_SINH {
    public static void func(Scanner scan) {
        int n = scan.nextInt();
        
        List<Student> students = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            scan.nextLine();
            Student student = new Student(i+1, scan.nextLine());

            float[] temp = new float[10];
            for (int j = 0; j < 10; j++) {
                temp[j] = scan.nextFloat();
            }
            student.setPoint(temp);
            students.add(student);
        }
        Student.order(students);

        for (Student student : students) {
            System.out.println(student);
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}