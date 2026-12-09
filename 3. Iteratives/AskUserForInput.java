import java.util.Scanner;

public class AskUserForInput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String userInput;
        System.out.println("Enter response? (Y/N)");

        while (true) {
            userInput = scanner.nextLine().trim().toUpperCase();
            if (userInput.equals("Y"))
                System.out.println("Please enter your next input:");
            else if (userInput.equals("N")) {
                System.out.println("Exiting the program.");
                break; 
            } else
                System.out.println("Invalid input. Please enter Y or N.");
        }
        scanner.close();
    }
}
