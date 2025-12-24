package Model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Transaction {

    // LOG A TRANSACTION
    public static void logTransaction(int accountId,
                                      String type,
                                      double amount,
                                      Integer receiverAccountId) {

        String sql =
                "INSERT INTO transactions " +
                "(account_id, txn_type, amount, receiver_account_id) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accountId);
            ps.setString(2, type);
            ps.setDouble(3, amount);

            if (receiverAccountId == null) {
                ps.setNull(4, java.sql.Types.INTEGER);
            } else {
                ps.setInt(4, receiverAccountId);
            }

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SIMPLE REPORT (OLD STYLE – NO LIST)
    public static void printReport(int accountId) {

        String sql =
                "SELECT txn_type, amount, txn_time " +
                "FROM transactions WHERE account_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accountId);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Transaction Report ---");

            while (rs.next()) {
                System.out.println(
                        rs.getString("txn_type") + " | " +
                        rs.getDouble("amount") + " | " +
                        rs.getTimestamp("txn_time")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
