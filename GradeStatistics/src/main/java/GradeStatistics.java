import java.util.ArrayList;

public class GradeStatistics {
    ArrayList<Integer> grades;
    public GradeStatistics(){
        this.grades = new ArrayList<>();
    }

    public void addGrade(int grade){
        if(grade >= 0 && grade <= 100)
            this.grades.add(grade);
    }

    public void averageGrade(){
        int sum = 0;
        int numGrades = grades.size();

        for(Integer grade:grades){
            sum+=grade;
        }
        double average = (double) sum/numGrades;

        System.out.println("Point average (all): " + average);
    }

    public void averagePassing(){
        int sum = 0;
        int count = 0;
        for(Integer grade:grades){
            if(grade >= 50){
                sum+=grade;
                count++;
            }
        }
        if(count == 0){
            System.out.println("Point average (passing): -");
        }
        double average = (double) sum/count;
        System.out.println("Point average (passing): " + average);
    }

    public void passPercent(){
        int passCount = 0;
        for(int grade:grades){
            if(grade>=50){
                passCount++;
            }
        }
        double passPercent =  100* (double) passCount/grades.size();
        System.out.println("Pass percentage: " + passPercent);
    }

    public void gradeDistibution(){
        int[] gradesDistribution  = {0,0,0,0,0,0};
        for(int grade:grades){
            if(grade < 50){
                gradesDistribution[0] += 1;
            } else if(grade < 60){
                gradesDistribution[1] += 1;
            } else if(grade < 70){
                gradesDistribution[2] += 1;
            } else if(grade < 80){
                gradesDistribution[3] += 1;
            } else if(grade < 90){
                gradesDistribution[4] += 1;
            } else{
                gradesDistribution[5] += 1;
            }
        }

        for(int i=gradesDistribution.length-1; i>-1; i--){
            System.out.print(i + ": ");
            for(int j=0; j<gradesDistribution[i]; j++){
                printDistribution();
            }
            System.out.print("\n");
        }
    }

    public void printDistribution(){
        System.out.print("*");
        
    }
    
    public String toString(){
        return "Grades: " + grades;
    }

}
