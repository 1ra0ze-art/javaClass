import java.util.Scanner;

public class EvenOddCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[15];
        int evenCount = 0, oddCount = 0;

        System.out.println("Enter 15 integers:");
        for (int i = 0; i < 15; i++) {
            numbers[i] = scanner.nextInt();
        }

        for (int num : numbers) {
            if (num % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }
        scanner.close();

        System.out.println("Even numbers count: " + evenCount);
        System.out.println("Odd numbers count: " + oddCount);
    }
}