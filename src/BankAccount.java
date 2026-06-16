public class BankAccount {
    private String accountId;
    private double balance;

    public BankAccount() {
    }

    public BankAccount(String accountId, double balance) {
        this.accountId = accountId;
        this.balance = balance;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Số tiền gửi phải lớn hơn 0");
        }
        balance += amount;
        System.out.println("Gửi tiền thành công");
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Số tiền gửi phải lớn hơn 0");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Số dư không đủ");
        }
        balance -=amount;
        System.out.println("Rút tiền thành công");
    }

    public void transfer(BankAccount receiver, double amount) {
        if (receiver == null) {
            throw new IllegalArgumentException("Tài khoản đích không tồn tại");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Số tiền chuyển phải lớn hơn 0");
        }

        if (amount > balance) {
            throw new IllegalArgumentException("Số dư không đủ để chuyển");
        }

        balance -= amount;
        receiver.balance += amount;

        System.out.println("Chuyển tiền thành công!");
    }

    @Override
    public String toString() {
        return "accountId= " + accountId  + ", balance=" + balance;
    }
}
