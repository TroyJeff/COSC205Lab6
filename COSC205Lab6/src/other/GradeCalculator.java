package other;
public class GradeCalculator {
    public String calculate(double score) {
        String grade = "";
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Percentage must be between 0 and 100");
        } else if (score >= 90) {
            grade = "A+";
        } else if (score >= 85) {
            grade = "A";
        } else if (score >= 80) {
            grade = "A-";
        } else if (score >= 76) {
            grade = "B+";
        } else if (score >= 72) {
            grade = "B";
        } else if (score >= 68) {
            grade = "B-";
        } else if (score >= 64) {
            grade = "C+";
        } else if (score >= 60) {
            grade = "C";
        } else if (score >= 55) {
            grade = "C-";
        } else if (score >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }
        return grade;
    }
}
