import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.*; 
import java.util.*;

public class Bank { private final String FILE_NAME = "accounts.txt"; private Scanner sc = new Scanner(System.in);

public void createAccount() throws IOException {
    System.out.print("Enter name: ");
    String name = sc.nextLine();
    System.out.print("Enter account number: ");
    String accNo = sc.nextLine();
    System.out.print("Enter initial balance: ");
    double balance = sc.nextDouble();
    sc.nextLine(); // consume newline

    Account acc = new Account(name, accNo, balance);
    BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true));
    writer.write(acc.toFileString());
    writer.newLine();
    writer.close();

    System.out.println("Account created successfully.");
}
    public void deposit() throws IOException {
    System.out.print("Enter account number: ");
    String accNo = sc.nextLine();
    System.out.print("Enter deposit amount: ");
    double amount = sc.nextDouble();
    sc.nextLine();

    List<Account> accounts = readAccounts();
    boolean found = false;
    for (Account acc : accounts) {
        if (acc.getAccountNumber().equals(accNo)) {
            acc.deposit(amount);
            found = true;
            break;
        }
    }

    if (found) {
        writeAccounts(accounts);
        System.out.println("Deposit successful.");
    } else {
        System.out.println("Account not found.");
    }
}

public void withdraw() throws IOException {
    System.out.print("Enter account number: ");
    String accNo = sc.nextLine();
    System.out.print("Enter withdrawal amount: ");
    double amount = sc.nextDouble();
    sc.nextLine();
    List<Account> accounts = readAccounts();
    boolean found = false;
    for (Account acc : accounts) {
        if (acc.getAccountNumber().equals(accNo)) {
            if (acc.withdraw(amount)) {
                found = true;
                break;
            } else {
                System.out.println("Insufficient balance.");
                return;
            }
        }
    }

    if (found) {
        writeAccounts(accounts);
        System.out.println("Withdrawal successful.");
    } else {
        System.out.println("Account not found.");
    }
}

public void checkBalance() throws IOException {
    System.out.print("Enter account number: ");
    String accNo = sc.nextLine();

    List<Account> accounts = readAccounts();
    for (Account acc : accounts) {
        if (acc.getAccountNumber().equals(accNo)) {
            System.out.println("Account Holder: " + acc.getName());
            System.out.println("Current Balance: Rs. " + acc.getBalance());
            return;
              }
    }
    System.out.println("Account not found.");
}

private List<Account> readAccounts() throws IOException {
    List<Account> accounts = new ArrayList<>();
    File file = new File(FILE_NAME);
    if (!file.exists()) return accounts;

    BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
    String line;
    while ((line = reader.readLine()) != null) {
        String[] parts = line.split(",");
        if (parts.length == 3) {
            String name = parts[0];
            String accNo = parts[1];
            double balance = Double.parseDouble(parts[2]);
            accounts.add(new Account(name, accNo, balance));
        }
    }
    reader.close();
    return accounts;
}
private void writeAccounts(List<Account> accounts) throws IOException {
    BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));
    for (Account acc : accounts) {
        writer.write(acc.toFileString());
        writer.newLine();
    }
    writer.close();
}

}




