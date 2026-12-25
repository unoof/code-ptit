import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class Student {
    String name;
    int AC;
    int submit;

    public Student(String name, int AC, int submit) {
        this.name = name;
        this.AC = AC;
        this.submit = submit;
    }

    public String getName() {
        return name;
    }

    public int getAC() {
        return AC;
    }

    public int getSubmit() {
        return submit;
    }

    public static void order(List<Student> students) {
        Collections.sort(students, new Comparator<Student>() {
            @Override 
            public int compare(Student s1, Student s2) {
                int AC1 = s1.getAC();
                int AC2 = s2.getAC();

                if (AC1 == AC2) {
                    int sub1 = s1.getSubmit();
                    int sub2 = s2.getSubmit();

                    if (sub1 == sub2) {
                        String n1 = s1.getName();
                        String n2 = s2.getName();

                        return n1.compareTo(n2);
                    }
                    return Integer.compare(sub1, sub2);
                }
                return Integer.compare(AC2, AC1);
            }
        });
    }

    @Override 
    public String toString() {
        return String.format("%s %d %d", name, AC, submit);
    }
}

public class J05042_BẢNG_XẾP_HẠNG {
    public static void func(Scanner scan) {
        int n = scan.nextInt();
        
        List<Student> students = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            scan.nextLine();
            Student student = new Student(scan.nextLine(), scan.nextInt(), scan.nextInt());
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