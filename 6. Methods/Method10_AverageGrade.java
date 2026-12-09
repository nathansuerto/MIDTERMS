import java.util.*;
public class Method10_AverageGrade {
    public static void main(String args[]){
        Scanner g = new Scanner(System.in);
        int prelim_grade, midterm_grade, final_grade;

        System.out.print("Enter Prelim Grade : ");
        prelim_grade = g.nextInt();
        System.out.print("Enter Midterm Grade : ");
        midterm_grade = g.nextInt();
        System.out.print("Enter Final Grade : ");
        final_grade = g.nextInt(); 

        int sum_grades = addGrades(prelim_grade,midterm_grade,final_grade);
        double average_grade = averageGrade(sum_grades);

        System.out.println("Average Grade = " + average_grade);
    }

    public static int addGrades(int p,int m,int f){
        return (p + m + f);
    } 

    public static double averageGrade(int sg){
        return (sg / 3);
    }    
}
