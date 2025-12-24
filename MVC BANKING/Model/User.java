package Model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class User {

    // REGISTER USER
    public static boolean register(String username, String password) {

        String sql =
                "INSERT INTO users (username, password) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ps.executeUpdate();
            return true;   // registration success

        } catch (Exception e) {
            return false;  // username exists or error
        }
    }

    // LOGIN USER
    public static int login(String username, String password) {

        String sql =
                "SELECT user_id FROM users WHERE username=? AND password=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("user_id"); // login success
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1; // login failed
    }
}
