import java.util.*;
public class RightTriangle{
   public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int height, i = 1;
        System.out.print("Enter Height Value :: ");
        height = s.nextInt();
        while (i <= height){
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            i++;
            System.out.println();
        }     
        s.close();
   }
}