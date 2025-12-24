package Controller;

import Model.Account;
import Model.Transaction;
import View.BankView;

public class AccountController {

    private final BankView view;

    public AccountController(BankView view) {
        this.view = view;
    }

    public void deposit(int userId) {

        double amount = view.readAmount();

        if (amount <= 0) {
            view.showMessage("Invalid amount.");
            return;
        }

        if (Account.deposit(userId, amount)) {
            Transaction.logTransaction(userId, "DEPOSIT", amount, null);
            view.showMessage("Deposit successful.");
        } else {
            view.showMessage("Deposit failed.");
        }
    }

    public void withdraw(int userId) {

        double amount = view.readAmount();

        if (amount <= 0) {
            view.showMessage("Invalid amount.");
            return;
        }

        if (Account.withdraw(userId, amount)) {
            Transaction.logTransaction(userId, "WITHDRAW", amount, null);
            view.showMessage("Withdraw successful.");
        } else {
            view.showMessage("Insufficient balance.");
        }
    }

    public void checkBalance(int userId) {

        double balance = Account.getBalance(userId);

        if (balance >= 0) {
            view.showBalance(balance);
        } else {
            view.showMessage("Error fetching balance.");
        }
    }

    // TRANSFER FEATURE
   public void transfer(int fromUserId) {

    view.showMessage("Enter receiver user ID");
    int toUserId = view.readInt();

    double amount = view.readAmount();

    boolean success =
            Account.transfer(fromUserId, toUserId, amount);

    if (success) {
        Transaction.logTransaction(
                fromUserId, "TRANSFER", amount, toUserId);
        view.showMessage("Transfer successful.");
    } else {
        view.showMessage("Transfer failed.");
    }
}

}
