public class PrePostIncrement {
    public static void main(String[] args) {
        int x = 5;
        int y = x++;                
        System.out.println(x);      
        System.out.println(y);      

        int z = 5;
        System.out.println(++z);    
        System.out.println(z++);    
        System.out.println(z);      
    }
}
