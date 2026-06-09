import java.util.*;
import java.time.LocalDateTime;
class FraudDetector {
    public static void checkTransaction(double amount) {
        if (amount >= 50000) {
            System.out.println("⚠ FRAUD ALERT: Large transaction detected!");
        }
    }
}
// Transaction Class
class Transaction {
    private String type;
    private double amount;
    private LocalDateTime timestamp;

    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    public void display() {
        System.out.println(type + " |" + amount + " | " + timestamp);
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }
}

// Fraud Detector Class


// Analytics Class
class Analytics {
    private double totalDeposits = 0;
    private double totalWithdrawals = 0;

    public void addDeposit(double amount) {
        totalDeposits += amount;
    }

    public void addWithdrawal(double amount) {
        totalWithdrawals += amount;
    }

    public void showAnalytics() {
        System.out.println("\n===== TRANSACTION ANALYTICS =====");
        System.out.println("Total Deposits   : " + totalDeposits);
        System.out.println("Total Withdrawals: " + totalWithdrawals);
        System.out.println("Net Flow         : " + (totalDeposits - totalWithdrawals));
    }
}

// Account Class
class Account {

    private String userName;
    private double balance;
    private int pin; 
    private ArrayList<Transaction> history;
    private Analytics analytics;

    public Account(String userName, double balance, int pin) {
        this.userName = userName;
        this.balance = balance;
        this.pin = pin;
        history = new ArrayList<>();
        analytics = new Analytics();
    }

    public String getUserName() {
        return userName;
    }

    public boolean verifyPin(int enteredPin) {
        return pin == enteredPin;
    }

    public void changePin(int newPin) {
        pin = newPin;
        System.out.println("PIN changed successfully.");
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }

        balance += amount;

        history.add(new Transaction("Deposit", amount));
        analytics.addDeposit(amount);

        System.out.println("Deposit Successful.");
    }

    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount.");
            
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient Balance.");
            return;
        }

        FraudDetector.checkTransaction(amount);

        balance -= amount;

        history.add(new Transaction("Withdrawal", amount));
        analytics.addWithdrawal(amount);

        System.out.println("Withdrawal Successful.");
    }

    public void miniStatement() {

        System.out.println("\n===== MINI STATEMENT =====");

        if (history.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (Transaction t : history) {
            t.display();
        }
    }

    public void showAnalytics() {
        analytics.showAnalytics();
    }
}

// Main ATM Class
class SmartATM {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account account =
                new Account("Vishal Nayak", 50000, 2007);

        int attempts = 0;
        boolean authenticated = false;

        System.out.println("================================");
        System.out.println(" SMART ATM MANAGEMENT SYSTEM ");
        System.out.println("================================");

        while (attempts < 3) {

            System.out.print("Enter PIN: ");
            int enteredPin = sc.nextInt();

            if (account.verifyPin(enteredPin)) {
                authenticated = true;
                break;
            } else {
                attempts++;
                System.out.println("Incorrect PIN.");
            }
        }

        if (!authenticated) {
            System.out.println("Account Locked. Too many attempts.");
            return;
        }

        int choice;

        do {

            System.out.println("\n========== MENU ==========");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Mini Statement");
            System.out.println("5. Change PIN");
            System.out.println("6. Transaction Analytics");
            System.out.println("7. Exit");
            System.out.print("Enter Choice: ");

            try {

                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Deposit Amount: ");
                        double dep = sc.nextDouble();
                        account.deposit(dep);
                        break;

                    case 2:
                        System.out.print("Enter Withdrawal Amount: ");
                        double wd = sc.nextDouble();
                        account.withdraw(wd);
                        break;

                    case 3:
                        System.out.println(
                                "Current Balance: " +
                                        account.getBalance());
                        break;

                    case 4:
                        account.miniStatement();
                        break;

                    case 5:
                        System.out.print("Enter New PIN: ");
                        int newPin = sc.nextInt();
                        account.changePin(newPin);
                        break;

                    case 6:
                        account.showAnalytics();
                        break;

                    case 7:
                        System.out.println("Thank You For Using Smart ATM.");
                        break;

                    default:
                        System.out.println("Invalid Choice.");
                }

            } catch (Exception e) {

                System.out.println("Invalid Input.");
                sc.nextLine();
                choice = 0;
            }

        } while (choice != 7);

        sc.close();
    }
}