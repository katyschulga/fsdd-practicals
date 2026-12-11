package fsdd;
import java.util.Scanner;

public class Divisible {
       
    public static void main(String[] args) {

        int value;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number between 1 and 10");
        value = Integer.parseInt(scanner.nextLine());

        for (int i = 1; i < 1000; i++) {
            if (i % value == 0) {
                System.out.println(i);
            }

        }

    }
}
