
public class Main {

    public static void main(String[] args) {

        String studentName = "Omar";

        double[] grades = {
                95, 88, 92, 85, 90
        };

        GradeCalculator calculator = new GradeCalculator();

        double average = calculator.calculateAverage(grades);

        String finalGrade = calculator.calculateGrade(average);

        System.out.println("================================");
        System.out.println("   STUDENT GRADE MANAGEMENT");
        System.out.println("================================");

        System.out.println("Student Name: " + studentName);
        System.out.println("Number of Subjects: " + grades.length);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Final Grade: " + finalGrade);

        System.out.println("================================");
        System.out.println("Application executed successfully!");
    }
}
