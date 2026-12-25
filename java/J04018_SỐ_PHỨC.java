import java.util.Scanner;

class complexNum {
    int real;
    int imaginary;

    public complexNum(int real, int imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    public complexNum plus(complexNum B) {
        return new complexNum(real+B.real, imaginary+B.imaginary);
    }

    public complexNum multiply(complexNum B) {
        return new complexNum(real*B.real - imaginary*B.imaginary, real*B.imaginary + imaginary*B.real);
    }

    @Override
    public String toString() {
        if (imaginary < 0) {
            this.imaginary = Math.abs(imaginary);
            return String.format("%d - %di", real, imaginary);
        }
        return String.format("%d + %di", real, imaginary);
    }
}

public class J04018_SỐ_PHỨC {
    public static void func(Scanner scan) {
        int[] temp = new int[4];

        for (int i = 0; i < 4; i++) {
            temp[i] = scan.nextInt();
        }

        complexNum A = new complexNum(temp[0], temp[1]);
        complexNum B = new complexNum(temp[2], temp[3]);

        System.out.println(((A.plus(B)).multiply(A)) + ", " + (A.plus(B)).multiply((A.plus(B))));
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