import java.util.HashMap;
import java.util.Map;

public class StudentGrades {
    public static void main(String[] args) {

        HashMap<String, Double> studentGPA = new HashMap<>(); //a
        
        //b
        studentGPA.put("Zhala",   3.9);
        studentGPA.put("Jala",     3.2);
        studentGPA.put("Nilfar", 3.7);
        studentGPA.put("Aytac",   3.9);
        studentGPA.put("Bilash",     2.8);
        studentGPA.put("Ulkar",   3.5);
        studentGPA.put("Aysel",   2.5);

        System.out.println("Student GPA Lis");
        for (Map.Entry<String, Double> entry : studentGPA.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        //c
        double highestGPA = 0.0;
        for (double gpa : studentGPA.values()) {
            if (gpa > highestGPA)
                highestGPA = gpa;
        }

        System.out.println("\nStudent(s) with Highest GPA (" + highestGPA + ")");
        for (Map.Entry<String, Double> entry : studentGPA.entrySet()) {
            if (entry.getValue() == highestGPA)
                System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        //d
        double totalGPA = 0.0;
        for (double gpa : studentGPA.values()) {
            totalGPA += gpa;
        }
        double averageGPA = totalGPA / studentGPA.size();

        System.out.println("\nAverage GPA");
        System.out.printf("Average GPA: %.2f%n", averageGPA);

        //e
        int countBelowAverage = 0;
        System.out.println("\nStudents Below Average GPA");
        for (Map.Entry<String, Double> entry : studentGPA.entrySet()) {
            if (entry.getValue() < averageGPA) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
                countBelowAverage++;
            }
        }
        System.out.println("Number of students below average: " + countBelowAverage);
    }
}