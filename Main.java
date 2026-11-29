import java.util.Scanner;

public class Main {
     static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {

      //  BANKING PROGRAM.

//        Get and process users choice
      //  Declare variable
      //    Display Menu
      //   Get and process users choice
      //   Show balance()
      //    Deposit()
      //     Withdraw()
      //    Exit Message

        double balance = 0;
        boolean isRunning = true;
        int choice;

        while(isRunning) {

            System.out.println("***************");
            System.out.println("BANKING PROGRAM");
            System.out.println("***************");
            System.out.println("1. Show balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("***************");

            System.out.print("Enter your choice (1-4): ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance += deposit();
                case 3 -> balance -= withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("INVALID CHOICE");
            }
        }
        System.out.println("**************************");
        System.out.println("Thank You! Have A Nice Day!");
        System.out.println("**************************");

        scanner.close();

    }
    static void showBalance(double balance){
        System.out.println("***************");
        System.out.printf("Your current balance is: $%.2f\n", balance);

    }
    static double deposit(){

        double amount;

        System.out.print("ENTER AN AMOUNT TO BE DEPOSITED: $");
        amount = scanner.nextDouble();

        if(amount < 0){
            System.out.println("AMOUNT CAN'T BE NEGATIVE");
            return 0;
        }
        else {
            return amount;
        }

    }
    static double withdraw(double balance){

        double amount;
        System.out.print("ENTER AN AMOUNT TO BE WITHDRAWN: $");
        amount = scanner.nextDouble();

        if (amount > balance){
            System.out.println("INSUFFICIENT FUNDS.");
            return 0;

        }
        else if (amount <= 0){
            System.out.println("INVALID AMOUNT. WITHDRAWAL CANCELLED");
            return 0;
        }
        else {
            System.out.println("Successfully Withdrew $" + amount);
            return amount;
        }

    }
}