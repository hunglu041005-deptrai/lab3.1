import java.util.Scanner;

public class bai8 {
    String title;
    String author;
    double price;
    int year;

    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Title: ");
        title = sc.nextLine();
        System.out.print("Author: ");
        author = sc.nextLine();
        System.out.print("Price: ");
        price = sc.nextDouble();
        System.out.print("Year: ");
        year = sc.nextInt();
    }

    void display() {
        System.out.println("Title: " + title +
                " – Author: " + author +
                " – Price: " + price +
                " – Year: " + year);
    }

    boolean isExpensive() {
        return price > 200000;
    }

    boolean isOldBook() {
        return year < 2015;
    }

    public static void main(String[] args) {
        bai8 b = new bai8();
        b.input();
        b.display();
        System.out.println("Expensive? " + b.isExpensive());
        System.out.println("Old book? " + b.isOldBook());
    }
}
