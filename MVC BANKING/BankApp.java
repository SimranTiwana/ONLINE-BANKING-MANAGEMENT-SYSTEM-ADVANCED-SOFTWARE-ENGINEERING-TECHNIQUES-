import Controller.AccountController;
import Controller.UserController;
import Controller.TransactionController;
import View.BankView;

public class BankApp {

    public static void main(String[] args) {

        BankView view = new BankView();
        UserController userController = new UserController(view);
        AccountController accountController = new AccountController(view);
        TransactionController transactionController =
                new TransactionController();

        int currentUserId;

        while (true) {

            int choice = view.showWelcomeMenu();

            switch (choice) {

                case 1: // LOGIN
                    currentUserId = userController.login();

                    if (currentUserId != -1) {

                        boolean loggedIn = true;

                        while (loggedIn) {

                            int menuChoice = view.showMainMenu();

                            switch (menuChoice) {

                                case 1:
                                    accountController.deposit(currentUserId);
                                    break;

                                case 2:
                                    accountController.withdraw(currentUserId);
                                    break;

                                case 3:
                                    accountController.checkBalance(currentUserId);
                                    break;

                                case 4:
                                    accountController.transfer(currentUserId);
                                    break;

                                case 5:
                                    transactionController.showReport(currentUserId);
                                    break;

                                case 6:
                                    view.showMessage("Logged out.");
                                    loggedIn = false;
                                    break;

                                default:
                                    view.showMessage("Invalid option.");
                            }
                        }
                    }
                    break;

                case 2: // REGISTER
                    userController.register();
                    break;

                case 3: // EXIT
                    view.showMessage("Thank you for using the system.");
                    System.exit(0);
                    break;

                default:
                    view.showMessage("Invalid choice.");
            }
        }
    }
}
