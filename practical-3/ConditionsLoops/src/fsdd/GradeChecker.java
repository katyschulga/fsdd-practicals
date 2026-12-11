package fsdd;
import java.util.Scanner;

public class GradeChecker {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
    
        System.out.println("Input a line of text: ");

        String grade = scanner.nextLine();


        scanner.close();

        if (Integer.parseInt(grade) >= 40) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

    }

}
