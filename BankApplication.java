
import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Receive local variables using Scanner
        String bankName = scanner.nextLine();

        int userId = scanner.nextInt();
        scanner.nextLine(); // Consume pending newline after nextInt()

        String userName = scanner.nextLine();

        long accountNumber = scanner.nextLong();
        scanner.nextLine(); // Consume pending newline after nextLong()

        String accountType = scanner.nextLine();

        double openingBalance = scanner.nextDouble();

        // Create Bank object with dynamic values
        Bank bank = new Bank(bankName, userId, userName, accountNumber, accountType, openingBalance);
        int choice;

        // Menu using do-while loop
        do {
            System.out.println("\n==============================");
            System.out.println("       BANK APPLICATION");
            System.out.println("==============================");
            System.out.println("1. Display Complete Details");
            System.out.println("2. Deposit Amount");
            System.out.println("3. Withdraw Amount");
            System.out.println("4. Check Balance");
            System.out.println("5. Display Account Summary");
            System.out.println("6. Check Minimum Balance");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    bank.displayBankDetails();
                    bank.displayUserDetails();
                    bank.displayAccountDetails();
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = scanner.nextDouble();

                    if (bank.deposit(depositAmount)) {
                        System.out.println("Deposit succeeded!");
                        System.out.println("Updated Balance: $"
                                + bank.checkBalance());
                    } else {
                        System.out.println("Deposit failed! Invalid amount.");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = scanner.nextDouble();

                    if (bank.withdraw(withdrawAmount)) {
                        System.out.println("Withdrawal succeeded!");
                        System.out.println("Updated Balance: $"
                                + bank.checkBalance());
                    } else {
                        System.out.println(
                                "Withdrawal failed! Insufficient funds or invalid amount."
                        );
                    }
                    break;

                case 4:
                    System.out.println("Current Balance: $"
                            + bank.checkBalance());
                    break;

                case 5:
                    System.out.println(bank.createAccountSummary());
                    break;

                case 6:
                    System.out.print("Enter minimum balance: ");
                    double minimumBalance = scanner.nextDouble();

                    if (bank.hasMinimumBalance(minimumBalance)) {
                        System.out.println("Minimum balance is maintained.");
                    } else {
                        System.out.println(
                                "Minimum balance is not maintained."
                        );
                    }
                    break;

                case 0:
                    System.out.println(
                            "Thank you for using our banking system. Goodbye!"
                    );
                    break;

                default:
                    System.out.println(
                            "Invalid choice! Please select a valid option."
                    );
            }

        } while (choice != 0);
      
        // Call required methods
        // Generate and display account summary
        String summary = bank.createAccountSummary();
        System.out.println(summary);

        // Check minimum balance condition
        double minimumBalance = scanner.nextDouble();
        boolean isMaintained = bank.hasMinimumBalance(minimumBalance);

        if (isMaintained) {
            System.out.println("Minimum balance is maintained.");
        } else {
            System.out.println("Minimum balance is not maintained.");
        }

        // Close scanner resource
        scanner.close();
    }
}
