import java.util.Scanner;

public class bai4 {
    double radius;

    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Radius: ");
        radius = sc.nextDouble();
    }

    double getArea() {
        return Math.PI * radius * radius;
    }

    double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    boolean isBigCircle() {
        return getArea() > 100;
    }

    public static void main(String[] args) {
        bai4 c = new bai4();
        c.input();
        System.out.println("Area = " + c.getArea());
        System.out.println("Perimeter = " + c.getPerimeter());
        System.out.println("Big Circle? " + c.isBigCircle());
    }
}
