import java.util.*;
public class Method8_Q1{
    public static void main(String args[]){
        Scanner e = new Scanner(System.in);
        int base, exponent, product;

        System.out.print("Enter Base Number : ");
        base = e.nextInt();
        System.out.print("\nEnter Exponent Number : ");
        exponent = e.nextInt();
    
        product = baseExponent(base,exponent);   
        System.out.println("The answer is : " + product);
    }

    public static int baseExponent(int b,int e){
        int answer = 0;
        if (e == 0)
            answer = 1;
        else{    
            answer = b;
            for (int ctr=1;ctr < e;ctr++){
                answer = answer * b;
            }
        }
        return answer;
    }
}
