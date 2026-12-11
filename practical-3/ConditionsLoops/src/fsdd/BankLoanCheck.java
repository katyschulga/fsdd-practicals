package fsdd;

import java.util.Scanner;

public class BankLoanCheck {

    public static void main(String[] args) {
        
        int age;
        int annualSalary;
        int amountRequested;

        Scanner scanner = new Scanner(System.in);

        System.out.println("How old are you?");
        age = Integer.parseInt(scanner.nextLine());

        System.out.println("What is your annual salary?");
        annualSalary = Integer.parseInt(scanner.nextLine());

        System.out.println("How much would you like to borrow?");
        amountRequested = Integer.parseInt(scanner.nextLine());

        scanner.close();

        if (age >=25){
            if (annualSalary/6 >= amountRequested){
                System.out.println("Loan Approved");
            } else {
                System.out.println("Loan Denied");
            }
        } else if (age >= 18 && age < 25) {
            if (annualSalary/12 >= amountRequested){
                System.out.println("Loan Approved");
            } else {
                System.out.println("Loan Denied");
            }
        } else {
            System.out.println("You're too young for a loan");
        }
    
    }

}
