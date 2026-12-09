import java.util.*;
public class Factorial{
  public static void main(String[] args){
    Scanner s = new Scanner(System.in);
    int num, factorial = 1;

    System.out.print("Enter Number :: ");
    num = s.nextInt();

    for (int i = 1; i <= num; i++) {
      factorial = factorial * i;
    }

    System.out.println("Factorial = " + factorial);
    s.close();
  }
}