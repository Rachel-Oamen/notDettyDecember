
import java.util.Scanner;

public class SimpleAutomatedTellerMachine {
    public static void main(String[] args) {

        Scanner inputValue = new Scanner(System.in);

        String atmMenu = """

            Welcome to Apex Bank NG
            
            Select an option to continue
            
            Press 1 to Deposit
            Press 2 to Withdraw.
            Press 3 to Check Balance.
            Press 4 to Exit.
            

            """;

        int initialBalance = 1000;
        int selectNumber;

        do {
            System.out.println(atmMenu);

            System.out.print("Enter your choice: ");
            selectNumber = inputValue.nextInt();

            if (selectNumber == 4) {
                System.out.println("Thank you for banking with Apex Bank");
                break;
            }

            initialBalance = atmOptions(selectNumber, initialBalance, inputValue);

        } while (selectNumber != 4);

        inputValue.close();
    }

    public static int atmOptions(int selectNumber, int initialBalance, Scanner inputValue) {

        switch (selectNumber) {

            case 1:
                System.out.print("Enter amount to deposit: ");
                int depositAmount = inputValue.nextInt();

                if (depositAmount > 0) {
                    initialBalance += depositAmount;
                    System.out.println("Deposit successful!");
                    System.out.println("New Balance: ₦" + initialBalance);
                } else {
                    System.out.println("Invalid deposit amount.");
                }
                break;

            case 2:
                System.out.print("Enter amount to withdraw: ");
                int withdrawalAmount = inputValue.nextInt();

                if (withdrawalAmount <= 0) {
                    System.out.println("Invalid withdrawal amount.");
                } else if (withdrawalAmount > initialBalance) {
                    System.out.println("Insufficient balance!");
                } else {
                    initialBalance -= withdrawalAmount;
                    System.out.println("Withdrawal successful!");
                    System.out.println("Remaining Balance: ₦" + initialBalance);
                }
                break;

            case 3:
                System.out.println("Your Current Balance is: ₦" + initialBalance);
                break;

            default:
                System.out.println("Invalid! Please select between 1 and 4.");
        }

        return initialBalance;
    }
}
