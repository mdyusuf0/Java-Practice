import java.util.Scanner;

class Exercise {

    static void getAverage(double x, double y, double z) {
        double average = (x + y + z) / 3.0;
        System.out.println("Average of Given Numbers is: " + average);
    }

    public static void main(String... a) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter First Number:");
        double x = sc.nextDouble();

        System.out.println("Enter Second Number:");
        double y = sc.nextDouble();

        System.out.println("Enter Third Number:");
        double z = sc.nextDouble();

        getAverage(x, y, z); // No need to create object now
    }
}
