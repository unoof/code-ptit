import java.util.Scanner;

public class J03040_BIỂN_SỐ_ĐẸP {
    public static int[] takeNums(String s) {
        int[] temp = new int[5];
        String ss = s.substring(5);
        String[] tmp = ss.split("\\.");
        for (int i = 0; i < 3; i++) {
            temp[i] = Integer.valueOf(tmp[0].charAt(i) - '0');
        }
        for (int i = 3; i < 5; i++) {
            temp[i] = Integer.valueOf(tmp[1].charAt(i-3) - '0');
        }
        return temp;
    }

    public static boolean checkGoUp(int[] nums) {
        int last = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (last+1 != nums[i]) {
                return false;
            }
            last++;
        }
        return true;
    }

    public static boolean checkSame(int[] nums) {
        for (int i = 1; i < 3; i++) {
            if (nums[i-1] != nums[i]) {
                return false;
            }
        }
        if (nums[3] != nums[4]) {
            return false;
        }
        return true;
    }

    public static boolean checkNums(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 6 && nums[i] != 8) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkLucky(int[] nums) {
        return checkGoUp(nums) || checkNums(nums) || checkSame(nums);
    }

    public static void func(Scanner scan) {
        String s = scan.next();
        int[] nums = takeNums(s);
        System.out.println(checkLucky(nums) ? "YES" : "NO");
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int t = scan.nextInt();
        for (int i = 1; i <= t; i++) {
            func(scan);
        }

        scan.close();
    }
}