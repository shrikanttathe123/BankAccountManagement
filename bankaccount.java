import java.util.*;
class BankAccount {
    private int accountNumber;
    private String holderName;
    private double balance;

    public BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }
    public int getAccountNumber() {
        return accountNumber;
    }
    public double getBalance() {
        return balance;
    }
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }
        balance += amount;
        System.out.println("Deposited successfully.");
    }
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawn successfully.");
        }
    }
    public void display() {
        System.out.println("Account No: " + accountNumber);
        System.out.println("Name      : " + holderName);
        System.out.println("Balance   : " + balance);
        System.out.println("----------------------------");
    }
}
public class bankaccount {
    private static HashMap<Integer, BankAccount> accounts = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int choice=-1;
        do {
            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Account");
            System.out.println("5. View All Accounts");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input!");
                sc.next();
                continue;
            }
            choice = sc.nextInt();
            switch (choice) {
                case 1: createAccount(); break;
                case 2: deposit(); break;
                case 3: withdraw(); break;
                case 4: viewAccount(); break;
                case 5: viewAll(); break;
                case 6: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 6);
    }
        private static void createAccount() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        if (accounts.containsKey(accNo)) {
            System.out.println("Account already exists!");
            return;
        }
        sc.nextLine(); // clear buffer
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        if (balance < 0) {
            System.out.println("Invalid balance.");
            return;
        }
        accounts.put(accNo, new BankAccount(accNo, name, balance));
        System.out.println("Account created successfully.");
    }
    private static void deposit() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        BankAccount acc = accounts.get(accNo);
        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }
        System.out.print("Enter Amount: ");
        acc.deposit(sc.nextDouble());
    }
    private static void withdraw() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        BankAccount acc = accounts.get(accNo);
        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }
        System.out.print("Enter Amount: ");
        acc.withdraw(sc.nextDouble());
    }
    private static void viewAccount() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        BankAccount acc = accounts.get(accNo);
        if (acc == null) {
            System.out.println("Account not found.");
        } else {
            acc.display();
        }
    }
    private static void viewAll() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }
        for (BankAccount acc : accounts.values()) {
            acc.display();
        }
    }
}