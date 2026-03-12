public class SimpleWallet {
    private final String owner;
    private double balance;

    // 1. Constructor
    public SimpleWallet(String name, double initialDeposit) {
        this.owner = name;
        
        if (initialDeposit < 0) {
            this.balance = 0;
            System.out.println("Warning: Initial balance cannot be negative. Set to 0.");
        } else {
            this.balance = initialDeposit;
        }
    }

    // 2. Getter for Owner (This fixes your "never read" warning!)
    public String getOwner() {
        return this.owner;
    }

    // 3. Method to view balance (Uses both owner and balance)
    public String getBalanceInfo() {
        String formattedBalance = String.format("%,.0f", this.balance).replace(',', '.');
        return "Wallet of " + this.owner + " | Balance: IDR " + formattedBalance;
    }

    // 4. Logic: Deposit
    public boolean deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            return true;
        }
        return false;
    }

    // 5. Logic: Withdraw
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            return true;
        }
        return false;
    }

    // --- TESTING ---
    public static void main(String[] args) {
        SimpleWallet myWallet = new SimpleWallet("Alice", 50000);
        
        // This will now show the name and the balance!
        System.out.println(myWallet.getBalanceInfo());

        myWallet.deposit(25000);
        System.out.println("After deposit: " + myWallet.getBalanceInfo());

        if (!myWallet.withdraw(100000)) {
            System.out.println("Transaction Failed: Insufficient funds for " + myWallet.getOwner() + "!");
        }
    }
}