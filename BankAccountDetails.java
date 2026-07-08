class BankAccount {
    String name;
    int accountNumber;
    String bankName;
    double balance;

    BankAccount(String name, int accountNumber, String bankName, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.bankName = bankName;
        this.balance = balance;
    }

    void displayDetails() {
        System.out.println("\n--- Bank Account Details ---");
        System.out.println("Account Holder Name: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Bank Name: " + bankName);
        System.out.println("Balance: " + balance);
    }
}

public class BankAccountDetails {
    public static void main(String[] args) {

        BankAccount acc = new BankAccount("Naveen", 12345, "SBI", 5000);

        acc.displayDetails();
    }
}


