import java.io.IOException; import java.util.Scanner;

public class Main { public static void main(String[] args) throws IOException { Bank bank = new Bank(); Scanner sc = new Scanner(System.in); int choice;

do {
        System.out.println("\n====== Bank Management System ======");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Check Balance");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        switch (choice) {
            case 1:
                bank.createAccount();
                break;
            case 2:
                bank.deposit();
                break;
                 case 3:
                bank.withdraw();
                break;
            case 4:
                bank.checkBalance();
                break;
            case 5:
                System.out.println("Thank you for using our services!");
                break;
            default:
                System.out.println("Invalid choice. Try again.");
        }
    } while (choice != 5);
    sc.close();
}

}

