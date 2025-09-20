import java.util.Scanner;

public class AtmSimulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 10000.00;
        int choice;
        do {
            System.out.println("\nATM Menu:");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Deposit Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Your current balance is: " + balance);
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    if (withdrawAmount > balance) {
                        System.out.println("Insufficient balance! You cannot withdraw more than your balance.");
                    } else if (withdrawAmount <= 0) {
                        System.out.println("Invalid amount! Please enter a positive value.");
                    } else {
                        balance -= withdrawAmount;
                        System.out.println("Withdrawal successful! Your new balance is: " + balance);
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    if (depositAmount <= 0) {
                        System.out.println("Invalid amount! Please enter a positive value.");
                    } else {
                        balance += depositAmount;
                        System.out.println("Deposit successful! Your new balance is: " + balance);
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please select a valid option.");
            }
        } while (choice != 4);
    }
}
