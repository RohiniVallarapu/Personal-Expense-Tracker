import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.YearMonth;

public class ExpenseManager {

    private final Connection con;

    // Constructor
    public ExpenseManager(Connection con) {
        this.con = con;
    }

    // 1. Add Expense
    public void addExpense(String category, BigDecimal amount,
                           String description) throws SQLException {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }

        String sql = "INSERT INTO expenses " +
                     "(category, amount, description) VALUES (?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, category);
            ps.setBigDecimal(2, amount);
            ps.setString(3, description);

            ps.executeUpdate();
        }
    }

    // 2. View All Expenses
    public void viewExpenses() throws SQLException {

        String sql = "SELECT * FROM expenses ORDER BY id";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                Expense e = new Expense(
                    rs.getInt("id"),
                    rs.getString("category"),
                    rs.getBigDecimal("amount"),
                    rs.getString("description"),
                    rs.getTimestamp("expense_date").toLocalDateTime()
                );

                System.out.println(e);
                found = true;
            }

            if (!found) {
                System.out.println("No expenses found.");
            }
        }
    }

    // 3. Delete Expense
    public void deleteExpense(int id) throws SQLException {

        String sql = "DELETE FROM expenses WHERE id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Expense deleted successfully.");
            } else {
                System.out.println("Expense not found.");
            }
        }
    }

    // 4. Calculate Total Expenses
    public BigDecimal calculateTotal() throws SQLException {

        String sql = "SELECT COALESCE(SUM(amount), 0) AS total " +
                     "FROM expenses";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getBigDecimal("total");
            }

            return BigDecimal.ZERO;
        }
    }

    // 5. Filter Expenses by Category
    public void filterByCategory(String category) throws SQLException {

        String sql = "SELECT * FROM expenses " +
                     "WHERE LOWER(category) = LOWER(?) ORDER BY id";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, category);

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {

                    Expense e = new Expense(
                        rs.getInt("id"),
                        rs.getString("category"),
                        rs.getBigDecimal("amount"),
                        rs.getString("description"),
                        rs.getTimestamp("expense_date").toLocalDateTime()
                    );

                    System.out.println(e);
                    found = true;
                }

                if (!found) {
                    System.out.println("No matches exist.");
                }
            }
        }
    }

    // 6. Set Monthly Budget
    public void setMonthlyBudget(BigDecimal budget)
            throws SQLException {

        if (budget.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Budget must be positive.");
            return;
        }

        YearMonth currentMonth = YearMonth.now();

        String sql = "INSERT INTO monthly_budgets " +
                     "(budget_year, budget_month, amount) " +
                     "VALUES (?, ?, ?) " +
                     "ON DUPLICATE KEY UPDATE amount = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, currentMonth.getYear());
            ps.setInt(2, currentMonth.getMonthValue());
            ps.setBigDecimal(3, budget);
            ps.setBigDecimal(4, budget);

            ps.executeUpdate();

            System.out.println("Monthly budget set successfully.");
        }
    }

    // 7. Calculate Remaining Monthly Budget
    public BigDecimal getRemainingBudget() throws SQLException {

        YearMonth currentMonth = YearMonth.now();

        String sql = "SELECT b.amount - " +
                     "(SELECT COALESCE(SUM(e.amount), 0) " +
                     "FROM expenses e " +
                     "WHERE YEAR(e.expense_date) = b.budget_year " +
                     "AND MONTH(e.expense_date) = b.budget_month) " +
                     "AS remaining " +
                     "FROM monthly_budgets b " +
                     "WHERE b.budget_year = ? " +
                     "AND b.budget_month = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, currentMonth.getYear());
            ps.setInt(2, currentMonth.getMonthValue());

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getBigDecimal("remaining");
                }

                return null;
            }
        }
    }
}