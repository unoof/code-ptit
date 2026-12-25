import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class Student {
    String id;
    String name;
    String classes;
    float[] point;

    public Student(String id, String name, String classes, float p1, float p2, float p3) {
        this.id = id;
        this.name = name;
        this.classes = classes;
        this.point = new float[]{p1, p2, p3};
    }

    public String getName() {
        return name;
    }

    public static void order(List<Student> students) {
        Collections.sort(students, new Comparator<Student>() {
            @Override 
            public int compare(Student s1, Student s2) {
                String name1 = s1.getName();
                String name2 = s2.getName();

                return name1.compareTo(name2);
            }
        });
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %.1f %.1f %.1f", id, name, classes, point[0], point[1], point[2]);
    }
}

public class J05031_BẢNG_ĐIỂM_THÀNH_PHẦN_2 {
    public static void func(Scanner scan) {
        int n = scan.nextInt();
        
        List<Student> students = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            scan.nextLine();
            Student student = new Student(scan.nextLine(), scan.nextLine(), scan.nextLine(), scan.nextFloat(), scan.nextFloat(), scan.nextFloat());
            students.add(student);
        }
        Student.order(students);
        
        for (int i = 0; i < n; i++) {
            System.out.printf("%d %s\n", i+1, students.get(i));
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}