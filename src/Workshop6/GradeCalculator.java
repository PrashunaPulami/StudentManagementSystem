package Workshop6;

public class GradeCalculator {

    // Calculate average grade
    public double calculateAverage(double[] grades) {

        double total = 0;

        for (int i = 0; i < grades.length; i++) {
            total += grades[i];
        }

        if (grades.length == 0) {
            return 0;
        }

        return total / grades.length;
    }

    // Display grade based on average
    public void displayGrade(double average) {

        System.out.println("Average Grade: " + average);

        if (average >= 80) {
            System.out.println("Grade: A");
        } else if (average >= 70) {
            System.out.println("Grade: B");
        } else if (average >= 60) {
            System.out.println("Grade: C");
        } else if (average >= 50) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }
    }
}
