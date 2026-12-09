import java.util.*;
public class Method4_Add {
    public static void main(String args[]){
        Scanner e = new Scanner(System.in);
        int num1, num2, sum;
   
        System.out.print("Enter First Number : ");
        num1 = e.nextInt();
        System.out.print("\nEnter Second Number : ");
        num2 = e.nextInt();
       
        sum = add(num1,num2);   
        
        System.out.println("The sum is : " + sum);
     }
   
     public static int add(int n1,int n2){
        int s = n1 + n2;
        return s;
     } 
}
