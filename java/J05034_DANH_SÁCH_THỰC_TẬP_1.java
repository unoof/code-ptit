import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class Student {
    int tag;
    String id;
    String name;
    String classes;
    String email;
    String intern;

    public Student(int tag, String id, String name, String classes, String email, String intern) {
        this.tag = tag;
        this.id = id;
        this.name = name;
        this.classes = classes;
        this.email = email;
        this.intern = intern;
    }

    public String getIntern() {
        return intern;
    }

    public String getName() {
        return name;
    }

    public static void order(List<Student> students) {
        Collections.sort(students, new Comparator<Student>() {
            @Override 
            public int compare(Student s1, Student s2) {
                String n1 = s1.getName();
                String n2 = s2.getName();

                return n1.compareTo(n2);
            }
        });
    }

    @Override
    public String toString() {
        return String.format("%d %s %s %s %s %s", tag, id, name, classes, email, intern);
    }
}

public class J05034_DANH_SÁCH_THỰC_TẬP_1 {
    public static String fix(String s) {
        String temp = "";
        for (char iterable : s.toCharArray()) {
            temp += Character.toUpperCase(iterable);
        }
        return temp;
    }

    public static void func(Scanner scan) {
        int n = scan.nextInt();
        scan.nextLine();

        Map<String,List<Student>> studentMap = new HashMap<>();
        List<Student> students = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            Student student = new Student(i+1, scan.nextLine(), scan.nextLine(), scan.nextLine(), scan.nextLine(), scan.nextLine());
            students.add(student);
        }
        Student.order(students);
        
        for (int i = 0; i < n; i++) {
            studentMap.computeIfAbsent(students.get(i).getIntern(), k -> new ArrayList<>()).add(students.get(i));
        }

        int k = scan.nextInt();
        scan.nextLine();
        for (int i = 0; i < k; i++) {
            String intern = scan.nextLine();
            intern = fix(intern);
            for (Student student : studentMap.getOrDefault(intern, new ArrayList<>())) {
                System.out.println(student);
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}