package Controller;

import Model.Transaction;

public class TransactionController {

    public void showReport(int userId) {
        Transaction.printReport(userId);
    }
}
