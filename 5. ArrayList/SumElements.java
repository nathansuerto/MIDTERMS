import java.util.ArrayList;

public class SumElements {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(2);   
        numbers.add(4);   
        numbers.add(18);   
        numbers.add(33);   
        numbers.add(41);   

        int sumOfEvenNumbers = 0;
        for (Integer number : numbers) {
            if (number % 2 == 0) { 
                sumOfEvenNumbers += number;
            }
        }

        System.out.println("Sum of even numbers: " + sumOfEvenNumbers);
    }
}
