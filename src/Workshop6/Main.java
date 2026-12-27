package Workshop6;

public class Main {

    public static void main(String[] args) {

        GradeCalculator calculator = new GradeCalculator();

        double[] grades = {85, 75, 90, 80};

        double average = calculator.calculateAverage(grades);

        calculator.displayGrade(average);
    }
}
