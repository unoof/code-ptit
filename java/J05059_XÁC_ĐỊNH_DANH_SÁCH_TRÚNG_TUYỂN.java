import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class Student {
    String id;
    String name;
    float p1;
    float p2;
    float p3;
    boolean passOr;

    public Student(String id, String name, float p1, float p2, float p3) {
        this.id = id;
        this.name= name;
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }

    private float gift() {
        if (id.charAt(2) == '1') {
            return (float) 0.5;
        }
        else if (id.charAt(2) == '2') {
            return (float) 1;
        }
        else {
            return (float) 2.5;
        }
    }

    public void setPassOr(boolean passOr) {
        this.passOr = passOr;
    }

    public float total() {
        return p1*2 + p2 + p3 + gift();
    }

    public String getId() {
        return id;
    }

    public static void order(List<Student> students) {
        Collections.sort(students, new Comparator<Student>() {
            @Override 
            public int compare(Student s1, Student s2) {
                float p1 = s1.total();
                float p2 = s2.total();

                if (p1 == p2) {
                    String id1 = s1.getId();
                    String id2 = s2.getId();

                    return id1.compareTo(id2);
                }
                return Float.compare(p2, p1);
            }
        });
    } 

    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("#.#");
        return String.format("%s %s %s %s %s", id, name, df.format(gift()), df.format(total()), passOr ? "TRUNG TUYEN" : "TRUOT");
    }
}

public class J05059_XÁC_ĐỊNH_DANH_SÁCH_TRÚNG_TUYỂN {
    public static void func(Scanner scan) {
        int n = scan.nextInt();

        List<Student> students = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            scan.nextLine();
            Student stu = new Student(scan.nextLine(), scan.nextLine(), scan.nextFloat(), scan.nextFloat(), scan.nextFloat());
            students.add(stu);
        }
        Student.order(students);

        int k = scan.nextInt();
        float line = 0;
        for (Student student : students) {
            if (k > 0) {
                student.setPassOr(true);
            }
            else if (student.total() == line) {
                student.setPassOr(true);
            }
            else {
                student.setPassOr(false);
            }
            k--;
            if (k == 0) {
                line = student.total();
            }
        }

        System.out.printf("%.1f\n", line);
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