public class bai7 {
    String brand;
    String model;
    int speed;

    void accelerate(int value) {
        speed += value;
    }

    void brake(int value) {
        speed -= value;
        if (speed < 0)
            speed = 0;
    }

    void displayStatus() {
        System.out.println("model: " + model + " – Speed: " + speed);
    }

    boolean isOverSpeed() {
        return speed > 100;
    }

    public static void main(String[] args) {
        bai7 c = new bai7();
        c.brand = "Toyota";
        c.model = "Vios";

        c.accelerate(120);
        c.displayStatus();
        System.out.println("Over speed? " + c.isOverSpeed());

        c.brake(50);
        c.displayStatus();
    }
}
