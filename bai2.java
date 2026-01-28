import java.util.Scanner;

public class bai2 {
    double length, width;

    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Length: ");
        length = sc.nextDouble();
        System.out.print("Width: ");
        width = sc.nextDouble();
    }

    double getArea() {
        return length * width;
    }

    double getPerimeter() {
        return 2 * (length + width);
    }

    void display() {
        System.out.println("Length: " + length + " – Width: " + width);
    }

    // 🔥 MAIN ĐỂ RUN
    public static void main(String[] args) {
        bai2 r = new bai2();
        r.input();
        r.display();

        System.out.println("Area = " + r.getArea());
        System.out.println("Perimeter = " + r.getPerimeter());
    }
}
