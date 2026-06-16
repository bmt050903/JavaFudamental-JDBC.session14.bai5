import java.util.ArrayList;
import java.util.List;

public class Main {
    public static BankAccount findAccountById(List<BankAccount> accounts, String id) {
        for(BankAccount account : accounts) {
            if (account.getAccountId().equals(id)) {
                return account;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        List<BankAccount> accounts = new ArrayList<>();

        accounts.add(new BankAccount("Acc1",100));
        accounts.add(new BankAccount("Acc2",200));
        accounts.add(new BankAccount("Acc3",300));

        for (BankAccount account : accounts) {
            System.out.println(account);
        }

        //Nạp tiền
        try {
            findAccountById(accounts, "Acc1").deposit(111);
        }catch (Exception e) {
            System.out.println("Lỗi nạp tiền: " + e.getMessage());
        }

        //Rút tiền
        try {
            findAccountById(accounts, "Acc1").withdraw(123);
        }catch (Exception e) {
            System.out.println("Lỗi rút tiền: " + e.getMessage());
        }

        //Chuyển tiền
        try {
            BankAccount sender = findAccountById(accounts, "Acc1");
            BankAccount receiver = findAccountById(accounts, "Acc3");

            sender.transfer(receiver,15);
        } catch (Exception e) {
            System.out.println("Lỗi chuyển tiền" + e.getMessage());
        }

        System.out.println("****** DANH SÁCH SAU GIAO DỊCH ******");
        for (BankAccount account : accounts) {
            System.out.println(account);
        }
    }
}
