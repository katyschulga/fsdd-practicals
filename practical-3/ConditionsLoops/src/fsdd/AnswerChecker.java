package fsdd;
import java.util.Scanner;

public class AnswerChecker {

    public static void main(String[] args) {
        // Main method implementation
        Scanner scanner = new Scanner(System.in);
        
        char answer;

        System.out.println("This is the AnswerChecker class.");
        System.out.println("A do-while statemnt in java will be executed:");
        System.out.println("a) Exactly once");
        System.out.println("b) At least once");
        System.out.println("c) A predetermined number of times");

        
        answer = scanner.nextLine().charAt(0);

        scanner.close();

        if (answer == 'b'){
            System.out.println("Correct!");
        } else {
            System.out.println("Incorrect. The correct answer is b) At least once.");
        }

    }
}
