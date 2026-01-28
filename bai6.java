import java.util.Scanner;

public class bai6 {
    int id;
    String name;
    double price;
    int quantity;

    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("ID: ");
        id = sc.nextInt();
        sc.nextLine();
        System.out.print("Name: ");
        name = sc.nextLine();
        System.out.print("Price: ");
        price = sc.nextDouble();
        System.out.print("Quantity: ");
        quantity = sc.nextInt();
    }

    double getTotalPrice() {
        return price * quantity;
    }

    void discount(double percent) {
        price = price - price * percent / 100;
    }

    void display() {
        System.out.println("id:" + id + " – Name: " + name +
                " – Price: " + price + " – Quantity: " + quantity);
    }

    public static void main(String[] args) {
        bai6 p = new bai6();
        p.input();
        p.discount(10);
        p.display();
        System.out.println("Total = " + p.getTotalPrice());
    }
}
