
import java.util.*;
public class PrimeComposite{
    public static void main(String[] args){
        Scanner console = new Scanner(System.in);
        int num;
        System.out.print("Enter a Number :: ");
        num = console.nextInt();
        
        boolean isPrime = true;
        for (int i = 2; i * i <= num; i++) { 
            if (num % i == 0) {
                isPrime = false; 
                break;
            }
        }
        
        System.out.println(isPrime ? "Prime" : "Composite");
        console.close();
    }
}