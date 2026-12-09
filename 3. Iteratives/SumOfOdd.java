public class SumOfOdd {
    public static void main(String[] args) {
        int num = 1, sum = 0;
        while (num <= 10){
            sum = sum + num;    
            num = num + 2;      
        }
        System.out.println("Total = " + sum);
    }
}
