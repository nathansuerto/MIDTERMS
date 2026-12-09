import java.util.*;
public class Method7_Q2 {
    public static void main(String args[]){
      Scanner s = new Scanner(System.in);
      int month,day,year;
      String bday;

      System.out.print("Month : ");
      month = s.nextInt();
      System.out.print("Day : ");
      day = s.nextInt();
      System.out.print("Year : ");
      year = s.nextInt();

      bday = BirthDate(month,day,year);   
      System.out.println("My Birth Date is : " + bday);
    }

    public static String BirthDate(int m,int d,int y ){
      return (m + "/" + d + "/" + y);
  }    
}
