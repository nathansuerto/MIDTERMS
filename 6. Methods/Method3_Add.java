public class Method3_Add {
    public static void main(String args[]){
        int num1, num2, sum;
        
        num1 = 10;
        num2 = 5;   
          
        sum = add(num1,num2);   
        
        System.out.println("The sum is : " + sum);
     }
   
     public static int add(int n1,int n2){
        int s = n1 + n2;
        return s;
     } 
}
