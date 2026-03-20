
public class StudentGradeAnalyzer {

    // Method to calculate average
    public static double calculateAverage(int[] marks) {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return (double) sum / marks.length;
    }

    // Method to find maximum mark
    public static int findMax(int[] marks) {
        int max = marks[0];
        for (int mark : marks) {
            if (mark > max) max = mark;
        }
        return max; 
    }

    // Method to find minimum mark
    public static int findMin(int[] marks) {
        int min = marks[0];
        for (int mark : marks) {
            if (mark < min) min = mark;
        }
        return min;
    }

    public static void main(String[] args) {
        int[] marks = {45, 78, 56, 90, 34, 67, 88, 72, 50, 61};

        double average = calculateAverage(marks);
        int highest = findMax(marks);
        int lowest = findMin(marks);

        System.out.println("Average Mark: " + average);
        System.out.println("Highest Mark: " + highest);
        System.out.println("Lowest Mark: " + lowest);

        if (average >= 50) {
            System.out.println("Result: Pass");
        } else {
            System.out.println("Result: Fail");
        }
    }
}