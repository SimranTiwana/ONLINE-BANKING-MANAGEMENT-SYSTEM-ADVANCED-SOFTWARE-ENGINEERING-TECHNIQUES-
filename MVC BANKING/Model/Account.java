package Model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Account {

    // GET CURRENT BALANCE
    public static double getBalance(int userId) {

        String sql =
                "SELECT balance FROM accounts WHERE user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("balance");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1; // error or account not found
    }

    // DEPOSIT MONEY
    public static boolean deposit(int userId, double amount) {

        String sql =
                "UPDATE accounts SET balance = balance + ? WHERE user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setInt(2, userId);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // WITHDRAW MONEY
    public static boolean withdraw(int userId, double amount) {

        // Check current balance
        double balance = getBalance(userId);

        if (balance < amount || balance < 0) {
            return false; // insufficient balance
        }

        String sql =
                "UPDATE accounts SET balance = balance - ? WHERE user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setInt(2, userId);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    public static boolean transfer(int fromUserId,
                               int toUserId,
                               double amount) {

    if (amount <= 0) {
        return false;
    }

    double balance = getBalance(fromUserId);

    if (balance < amount) {
        return false;
    }

    withdraw(fromUserId, amount);
    deposit(toUserId, amount);

    return true;
}

}
