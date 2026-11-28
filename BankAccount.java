
public class BankAccount {

    private String accountHolder;
    private int accountNumber;
    private int balance;

    // Constructor
    public BankAccount(String accountHolder, int accountNumber, int balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Getters
    public String getAccountHolder() {
        return accountHolder;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public int getAccountBalance() {
        return balance;
    }

    // Deposit
    public String deposit(int amt) {

        if (amt <= 0) {
            return "Amount must be positive";
        }

        balance += amt;

        return "Deposit successful";
    }

    // Withdraw
    public String withdraw(int amt) {

        if (amt <= 0) {
            return "Amount must be positive";
        }

        if (amt > balance) {
            return "Insufficient balance";
        }

        balance -= amt;

        return "Withdrawal successful";
    }

    // Display account details
    public void displayAccountDetails() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    // Main method
    public static void main(String[] args) {

        BankAccount account = new BankAccount("Vismay", 12345, 5000);

        System.out.println(account.deposit(1000));
        System.out.println(account.withdraw(2000));

        System.out.println();

        account.displayAccountDetails();
    }
}
