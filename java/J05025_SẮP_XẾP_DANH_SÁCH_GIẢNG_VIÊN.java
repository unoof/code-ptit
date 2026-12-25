import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class Teacher {
    String id;
    String name;
    String subject;

    public Teacher(int id, String name, String subject) {
        this.id = String.format("GV%02d", id);
        this.name = name;
        this.subject = fixSubject(subject);
    }

    private String fixSubject(String s) {
        String[] temp = s.split(" ");
        String ans = "";

        for (String ss : temp) {
            ans += Character.toUpperCase(ss.charAt(0));
        }
        return ans;
    }

    public String getLastName() {
        return name.split(" ")[name.split(" ").length-1];
    }

    public String getId() {
        return id;
    }

    public static void order(List<Teacher> teachers) {
        Collections.sort(teachers, new Comparator<Teacher>() {
            @Override 
            public int compare(Teacher t1, Teacher t2) {
                String name1 = t1.getLastName();
                String name2 = t2.getLastName();

                if (name1.equals(name2)) {
                    String id1 = t1.getId();
                    String id2 = t2.getId();

                    return id1.compareTo(id2);
                }
                return name1.compareTo(name2);
            }
        });
    }

    @Override 
    public String toString() {
        return String.format("%s %s %s", id, name, subject);
    }
}

public class J05025_SẮP_XẾP_DANH_SÁCH_GIẢNG_VIÊN {
    public static void func(Scanner scan) {
        int n = scan.nextInt();
        scan.nextLine();

        List<Teacher> teachers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            Teacher teacher = new Teacher(i+1, scan.nextLine(), scan.nextLine());
            teachers.add(teacher);
        }
        Teacher.order(teachers);

        for (Teacher teacher : teachers) {
            System.out.println(teacher);
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}