import java.util.Scanner;

public class bai3 {
    int id;
    String name;
    double salary;

    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("ID: ");
        id = sc.nextInt();
        sc.nextLine();
        System.out.print("Name: ");
        name = sc.nextLine();
        System.out.print("Salary: ");
        salary = sc.nextDouble();
    }

    void display() {
        System.out.println("ID: " + id + " – Name: " + name + " – Salary: " + salary);
    }

    double calculateTax() {
        if (salary > 10000000)
            return salary * 0.1;
        return 0;
    }

public static void main(String[] args) {
    bai3 e = new bai3();
    e.input();
    e.display();
    System.out.println("Tax = " + e.calculateTax());
}
}
