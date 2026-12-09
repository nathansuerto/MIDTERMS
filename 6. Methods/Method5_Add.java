import java.util.*;
public class Method5_Add {
    public static void main(String[] args) {
        addtwo();
    }
    
    static void addtwo() {
        Scanner s = new Scanner(System.in); 
        int a,b,sum;
        System.out.println(" Enter 1st number: ");
        a=s.nextInt();
        System.out.println(" Enter 2nd number: ");
        b=s.nextInt();
        sum = a + b;
        System.out.println(" Sum is: " +sum);
    }
    
}
