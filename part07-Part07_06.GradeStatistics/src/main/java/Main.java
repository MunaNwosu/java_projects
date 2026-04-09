
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GradeStatistics grades = new GradeStatistics();
        System.out.println("Enter points total, -1 stops:");
        
        while (true) {
            
            int point = Integer.valueOf(scanner.nextLine());

            if(point == -1){
                break;
            }
            grades.addGrade(point);
        }
        System.out.println(grades);
        grades.averageGrade();
        grades.averagePassing();
        grades.passPercent();
        grades.gradeDistibution();
    }
}
