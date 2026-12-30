import java.util.Scanner;

public class Rectengle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        double l = sc.nextDouble();

        System.out.print("Enter width: ");
        double w = sc.nextDouble();

        double area = l * w;
        double perimeter = 2 * (l + w);

        System.out.println("Area = " + area);
        System.out.println("Perimeter = " + perimeter);
    }
}
