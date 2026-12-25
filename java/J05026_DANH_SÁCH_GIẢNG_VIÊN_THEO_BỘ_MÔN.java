import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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

    public static String fixSubject(String s) {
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

    public String getSubject() {
        return subject;
    }

    @Override 
    public String toString() {
        return String.format("%s %s %s", id, name, subject);
    }
}

public class J05026_DANH_SÁCH_GIẢNG_VIÊN_THEO_BỘ_MÔN {
    public static void func(Scanner scan) {
        int n = scan.nextInt();
        scan.nextLine();

        Map<String,List<Teacher>> teachers = new HashMap<>();
        for (int i = 0; i < n; i++) {
            Teacher teacher = new Teacher(i+1, scan.nextLine(), scan.nextLine());
            teachers.computeIfAbsent(teacher.getSubject(), k -> new ArrayList<>()).add(teacher);
        }

        int k = Integer.valueOf(scan.nextLine());
        for (int i = 0; i < k; i++) {
            String subject = scan.nextLine();
            subject = Teacher.fixSubject(subject);
            System.out.printf("DANH SACH GIANG VIEN BO MON %s:\n", subject);

            for (Teacher teacher : teachers.getOrDefault(subject, new ArrayList<>())) {
                System.out.println(teacher);
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        func(scan);

        scan.close();
    }
}