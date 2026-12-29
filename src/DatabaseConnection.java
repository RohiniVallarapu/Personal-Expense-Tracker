import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.Console;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DatabaseConnection {
    public static Connection getConnection(String password)
        throws SQLException {

        String url = "jdbc:mysql://localhost:3306/expense_tracker";
        String username = "root";
        return DriverManager.getConnection(url, username, password);
    }

    public static void main(String[] args) {

        Console console = System.console();

        if (console == null) {
            System.out.println("Run this program from the terminal.");
            return;
        }

        String password = new String(
            console.readPassword("Enter MySQL password: ")
        );

        try (Connection con = getConnection(password)) {

            System.out.println("Database connected successfully!");
            System.out.println("Database: " + con.getCatalog());
            String sql = "SELECT * FROM expenses";

            try (PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                rs.getInt("id") + " | " +
                rs.getString("category") + " | ₹" +
                rs.getBigDecimal("amount") + " | " +
                rs.getString("description") + " | " +
                rs.getTimestamp("expense_date")
        );
    }
}

        } catch (SQLException e) {
            System.out.println("Connection failed!");
            System.out.println(e.getMessage());
        }
    }
}