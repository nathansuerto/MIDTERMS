public class PrintBackward{
  public static void main(String[] args){
    int b = 10;
    while (b > 0){
      if (b != 7 && b != 3)
        System.out.println(b);
      
      b = b - 1;
    }
  }
}