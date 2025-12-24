package View;

import java.util.Scanner;

public class BankView {

    private final Scanner scanner = new Scanner(System.in);

    // WELCOME MENU
    public int showWelcomeMenu() {
        System.out.println("=== Welcome ===");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");

        return Integer.parseInt(scanner.nextLine());
    }

    // MAIN MENU
  public int showMainMenu() {
    System.out.println("\n--- Menu ---");
    System.out.println("1. Deposit");
    System.out.println("2. Withdraw");
    System.out.println("3. Check Balance");
    System.out.println("4. Transfer");
    System.out.println("5. Report");
    System.out.println("6. Logout");
    System.out.print("Choose an option: ");

    return Integer.parseInt(scanner.nextLine());
}


    // INPUT METHODS
    public String readUsername() {
        System.out.print("Username: ");
        return scanner.nextLine();
    }

    public String readPassword() {
        System.out.print("Password: ");
        return scanner.nextLine();
    }

    public double readAmount() {
        System.out.print("Enter amount: ");
        return Double.parseDouble(scanner.nextLine());
    }
    public int readInt() {
    System.out.print("Enter value: ");
    return Integer.parseInt(scanner.nextLine());
}


    // OUTPUT METHODS
    public void showMessage(String message) {
        System.out.println(message);
    }

    public void showBalance(double balance) {
        System.out.println("Current Balance: " + balance);
    }
}
