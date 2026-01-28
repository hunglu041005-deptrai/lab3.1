import java.util.Scanner;

public class Lab31_bai1 {
    int id;
    String name;
    double score;

    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("ID: ");
        id = sc.nextInt();
        sc.nextLine();
        System.out.print("Name: ");
        name = sc.nextLine();
        System.out.print("Score: ");
        score = sc.nextDouble();
    }

    void display() {
        System.out.println("ID: " + id + " - Name: " + name + " - Score: " + score);
    }

    boolean isPass() {
        return score >= 5;
    }

    // 🔥 MAIN Ở ĐÂY
    public static void main(String[] args) {
        Lab31_bai1 st = new Lab31_bai1();
        st.input();
        st.display();

        if (st.isPass()) {
            System.out.println("=> PASS");
        } else {
            System.out.println("=> FAIL");
        }
    }
}
