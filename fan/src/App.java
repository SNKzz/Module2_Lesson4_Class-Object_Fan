
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        Fan fan_1 = new Fan();
        Fan fan_2 = new Fan();
        System.out.println("__________________________________");
        System.out.println("- Khởi tạo đối tượng quạt thứ 1: ");
        do {
            System.out.print("+ Nhập tốc độ quạt (1 -> 3): ");
            if (scanner.hasNextInt()) {
                int speed = scanner.nextInt();
                if (speed < 1 || speed > 3) {
                    System.out.println("=> Invalid speed~ !");
                } else {
                    fan_1.set_speed(speed);
                    scanner.nextLine();
                    break;
                }
            } else {
                System.out.println("=> Invalid speed~ !");
                scanner.next();
            }

        } while (true);

        System.out.print("+ Nhập màu của quạt: ");
        String color = scanner.nextLine();
        fan_1.set_color(color);

        do {
            System.out.print("+ Nhập bán kính của quạt: ");
            if (scanner.hasNextDouble()) {
                double radius = scanner.nextDouble();
                fan_1.set_radius(radius);
                break;
            } else {
                System.out.println("=> Invalid radius~ !");
                scanner.next();
            }

        } while (true);

        do {
            System.out.print("+ Quạt có đang bật không? (true/false) : ");
            if (scanner.hasNextBoolean()) {
                boolean on = scanner.nextBoolean();
                fan_1.set_on(on);
                break;
            } else {
                System.out.println("=> Invalid status of Fan~ !");
                scanner.next();
            }

        } while (true);

        fan_1.to_string();

        System.out.println("- Khởi tạo đối tượng quạt thứ 2: ");
        do {
            System.out.print("+ Nhập tốc độ quạt (1 -> 3): ");
            if (scanner.hasNextInt()) {
                int speed = scanner.nextInt();
                if (speed < 1 || speed > 3) {
                    System.out.println("=> Invalid speed~ !");
                } else {
                    fan_2.set_speed(speed);
                    scanner.nextLine();
                    break;
                }
            } else {
                System.out.println("=> Invalid speed~ !");
                scanner.next();
            }

        } while (true);

        System.out.print("+ Nhập màu của quạt: ");
        String color2 = scanner.nextLine();
        fan_2.set_color(color2);

        do {
            System.out.print("+ Nhập bán kính của quạt: ");
            if (scanner.hasNextDouble()) {
                double radius = scanner.nextDouble();
                fan_2.set_radius(radius);
                break;
            } else {
                System.out.println("=> Invalid radius~ !");
                scanner.next();
            }

        } while (true);

        do {
            System.out.print("+ Quạt có đang bật không? (true/false) : ");
            if (scanner.hasNextBoolean()) {
                boolean on = scanner.nextBoolean();
                fan_2.set_on(on);
                break;
            } else {
                System.out.println("=> Invalid status of Fan~ !");
                scanner.next();
            }

        } while (true);

        fan_2.to_string();

    }
}
