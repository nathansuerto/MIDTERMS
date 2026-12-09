import java.util.*;
public class Method9_AverageGrade {
    public static void main(String args[]){
        averageGrade();
    }

    static void averageGrade(){
        Scanner g = new Scanner(System.in);
        int prelim_grade, midterm_grade, final_grade;
        double average_grade;
   
        System.out.print("Enter Prelim Grade : ");
        prelim_grade = g.nextInt();
        System.out.print("Enter Midterm Grade : ");
        midterm_grade = g.nextInt();
        System.out.print("Enter Final Grade : ");
        final_grade = g.nextInt();    
       
        average_grade = CalculateAverage(prelim_grade,midterm_grade,final_grade);
        System.out.println("Average Grade = " + average_grade);
    }

    public static double CalculateAverage(int p,int m,int f){
        double average = (p + m + f) / 3;
        return average;
    }    
}
