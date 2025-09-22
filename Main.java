import java.util.Scanner;

class Account {
    int AccNO;
    String AccName;
    double balance;
    String email;
    String PhNO;

    Account(int AccNO, String AccName, double balance, String email, String PhNO) {
        this.AccNO = AccNO;
        this.AccName = AccName;
        this.balance = balance;
        this.email = email;
        this.PhNO = PhNO;
    }

    double deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid");
            return balance;
        }
        balance += amount;
        return balance;
    }

    double withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid");
            return balance;
        }
        if (amount > balance) {
            System.out.println("Insufficient");
            return balance;
        }
        balance -= amount;
        return balance;
    }

    void displayAccountDetails() {
        System.out.println("Account Details:-");
        System.out.println("AccNO: " + AccNO);
        System.out.println("Account Holder Name: " + AccName);
        System.out.println("Balance: " + balance);
        System.out.println("Email: " + email);
        System.out.println("Phone Number: " + PhNO);
    }

    void updateContactDetails(String email, String PhNO) {
        this.email = email;
        this.PhNO = PhNO;
        System.out.println("Contact details updated");
    }

    public int getAccNO() {
        return AccNO;
    }
}

class UserInterface {
    Account[] accounts;
    int accountCount;
    Scanner sc;

    UserInterface(int size) {
        accounts = new Account[size];
        accountCount = 0;
        sc = new Scanner(System.in);
    }

    void createAccount() {
        if (accountCount >= accounts.length) {
            System.out.println("Account storage is full!");
            return;
        }

        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();

        System.out.print("Enter initial deposit amount: ");
        double balance = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter email address: ");
        String email = sc.nextLine();

        System.out.print("Enter phone number: ");
        String phone = sc.nextLine();

        int accNumber = 1000 + accountCount + 1;
        accounts[accountCount] = new Account(accNumber, name, balance, email, phone);
        System.out.println("Account created successfully with AccNO: " + accNumber);
        accountCount++;
    }

    Account findAccount(int AccNO) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getAccNO() == AccNO) {
                return accounts[i];
            }
        }
        return null;
    }

    void performDeposit() {
        System.out.print("Enter AccNO: ");
        int accNo = sc.nextInt();
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        Account acc = findAccount(accNo);
        if (acc != null) {
            acc.deposit(amount);
        } else {
            System.out.println("Account not found!");
        }
    }

    void performWithdrawal() {
        System.out.print("Enter AccNO: ");
        int accNo = sc.nextInt();
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        Account acc = findAccount(accNo);
        if (acc != null) {
            acc.withdraw(amount);
        } else {
            System.out.println("Account not found!");
        }
    }

    void showAccountDetails() {
        System.out.print("Enter AccNO: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        Account acc = findAccount(accNo);
        if (acc != null) {
            acc.displayAccountDetails();
        } else {
            System.out.println("Account not found!");
        }
    }

    void updateContact() {
        System.out.print("Enter AccNO: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        Account acc = findAccount(accNo);
        if (acc != null) {
            System.out.print("Enter new email: ");
            String email = sc.nextLine();
            System.out.print("Enter new phone number: ");
            String phone = sc.nextLine();
            acc.updateContactDetails(email, phone);
        } else {
            System.out.println("Account not found!");
        }
    }

    void mainMenu() {
        boolean running = true;
        while (running) {
            System.out.println("Banking Application:");
            System.out.println("1.Create a new account");
            System.out.println("2.Deposit Money");
            System.out.println("3.Withdraw Money");
            System.out.println("4.View Account Details");
            System.out.println("5.Update Contact Details");
            System.out.println("6.Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                createAccount();
            } else if (choice == 2) {
                performDeposit();
            } else if (choice == 3) {
                performWithdrawal();
            } else if (choice == 4) {
                showAccountDetails();
            } else if (choice == 5) {
                updateContact();
            } else if (choice == 6) {
                System.out.println("Thank you for using the Banking Application!");
                running = false;
            } else {
                System.out.println("Invalid choice, please try again.");
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        UserInterface obj = new UserInterface(10);
        
        obj.mainMenu();
    }
}