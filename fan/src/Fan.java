public class Fan {
    private static final int SLOW = 1;
    private static final int MEDIUM = 2;
    private static final int FAST = 3;

    private int speed = SLOW;
    private boolean on = false;
    private double radius = 5;
    private String color = "blue";

    public Fan() {
    }

    public void set_speed(int speed) {
        this.speed = speed;
    }

    public void set_on(boolean on) {
        this.on = on;
    }

    public void set_radius(double radius) {
        this.radius = radius;
    }

    public void set_color(String color) {
        this.color = color;
    }

    public int get_speed() {
        return this.speed;
    }

    public boolean get_on() {
        return this.on;
    }

    public double get_radius() {
        return this.radius;
    }

    public String get_color() {
        return this.color;
    }

    public void to_string() {
        if (this.get_on()) {
            System.out.println("\n=>  Đối tượng quạt đã khởi tạo: ");
            System.out.println("- Status: Fan is ON");
            System.out.println("- Speed: " + this.get_speed());
            System.out.println("- Color: " + this.get_color());
            System.out.println("- Radius: " + this.get_radius());
            System.out.println("__________________________________");
        } else {
            System.out.println("\n=> Đối tượng quạt đã khởi tạo: ");
            System.out.println("- Status: Fan is OFF");
            System.out.println("- Speed: " + this.get_speed());
            System.out.println("- Color: " + this.get_color());
            System.out.println("- Radius: " + this.get_radius());
            System.out.println("__________________________________");
        }

    }
}
