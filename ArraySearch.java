import java.util.Scanner;

public class ArraySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];
        boolean found = false;

        System.out.println("Enter 5 numbers:");

        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter number to search: ");
        int search = sc.nextInt();

        for (int i = 0; i < 5; i++) {
            if (a[i] == search) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Number found.");
        } else {
            System.out.println("Number not found.");
        }

        sc.close();
    }
}