import java.util.Scanner;

public class Bank {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 0;
        boolean accountCreated = false;

        while (true) {

            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    if (!accountCreated) {
                        System.out.print("Enter initial deposit: ");
                        balance = sc.nextDouble();

                        accountCreated = true;
                        System.out.println("Account created successfully!");
                    } else {
                        System.out.println("Account already exists!");
                    }
                    break;

                case 2:
                    if (accountCreated) {
                        System.out.print("Enter deposit amount: ");
                        double deposit = sc.nextDouble();

                        if (deposit > 0) {
                            balance += deposit;
                            System.out.println("Deposit successful!");
                        } else {
                            System.out.println("Invalid amount!");
                        }
                    } else {
                        System.out.println("Create account first!");
                    }
                    break;

                case 3:
                    if (accountCreated) {
                        System.out.print("Enter withdrawal amount: ");
                        double withdraw = sc.nextDouble();

                        if (withdraw > 0 && withdraw <= balance) {
                            balance -= withdraw;
                            System.out.println("Withdrawal successful!");
                        } else {
                            System.out.println("Invalid amount or insufficient balance!");
                        }
                    } else {
                        System.out.println("Create account first!");
                    }
                    break;

                case 4:
                    if (accountCreated) {
                        System.out.println("Current Balance: Rs." + balance);
                    } else {
                        System.out.println("Create account first!");
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using our Bank!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
