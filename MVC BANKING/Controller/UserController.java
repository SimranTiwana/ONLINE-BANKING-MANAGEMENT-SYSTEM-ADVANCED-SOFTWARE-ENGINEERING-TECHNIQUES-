package Controller;

import Model.User;
import View.BankView;

public class UserController {

    private final BankView view;

    public UserController(BankView view) {
        this.view = view;
    }

    // LOGIN FLOW
    public int login() {

        String username = view.readUsername();
        String password = view.readPassword();

        int userId = User.login(username, password);

        if (userId != -1) {
            view.showMessage("Login successful.");
            return userId;
        } else {
            view.showMessage("Invalid username or password.");
            return -1;
        }
    }

    // REGISTER FLOW
    public void register() {

        String username = view.readUsername();
        String password = view.readPassword();

        boolean success = User.register(username, password);

        if (success) {
            view.showMessage("Registration successful.");
        } else {
            view.showMessage("Registration failed. Username may exist.");
        }
    }
}
