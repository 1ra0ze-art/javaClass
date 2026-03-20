import java.util.Scanner;

public class MultiplicationTable {

    // Parameterized method as required
    public static void printTable(int number) {
        System.out.println("Multiplication Table for " + number + ":");
        for (int i = 1; i <= 12; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();

        if (num < 0) {
            System.out.println("Negative numbers are not allowed!");
        } else {
            printTable(num);
        }
        scanner.close();
    }
}