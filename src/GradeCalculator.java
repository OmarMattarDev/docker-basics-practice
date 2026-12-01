
public class GradeCalculator {

    public double calculateAverage(double[] grades) {

        double total = 0;

        for (double grade : grades) {
            total += grade;
        }

        return total / grades.length;
    }

    public String calculateGrade(double average) {

        if (average >= 90) {
            return "A";
        } else if (average >= 80) {
            return "B";
        } else if (average >= 70) {
            return "C";
        } else if (average >= 60) {
            return "D";
        } else {
            return "F";
        }
    }
}
