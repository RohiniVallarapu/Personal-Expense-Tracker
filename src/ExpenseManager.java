import java.util.ArrayList;
import java.math.BigDecimal;
import java.time.YearMonth;
public class ExpenseManager {
    private final ArrayList<Expense> expenses = new ArrayList<>();
    private int nextId = 1;
    private BigDecimal monthlyBudget = BigDecimal.ZERO;
    public void addExpense(String category, BigDecimal amount,
                       String description) {
        if(amount.compareTo(BigDecimal.ZERO) <= 0){
            System.out.println("Expense amount must be positive.");
            return;
        }
        // Create an Expense object
        Expense e1 = new Expense(nextId, category, amount, description);
        // Add it to the ArrayList
        expenses.add(e1);
        // Increment nextId
        nextId++;
    }
    public void viewExpenses(){
        //Check if empty
        if(expenses.isEmpty()){
            System.out.println("No expenses found.");
        }
        // Otherwise traverse and print
        else{
            for(Expense e : expenses){
                System.out.println(e);
            }
        }
    }
    public void deleteExpense(int id){
        // Traverse the ArrayList
        for(int i = 0; i < expenses.size(); i++){
        // Check whether ID matches
            if(expenses.get(i).getId() == id){
            // Remove and return if found
                expenses.remove(i);
                System.out.println("Item Removed.");
                return;
            }
        }
        // Otherwise print not found
        System.out.println("Expense not found.");
    }
    public BigDecimal calculateTotal() {
        BigDecimal total = BigDecimal.ZERO;
        // Traverse all expenses
        for(Expense e : expenses){
            // Add each expense amount to total
            total = total.add(e.getAmount());
        }
        //Return total
        return total;
    }
    public void filterByCategory(String category) {
        boolean found = false;
        // Traverse all expenses
        for(Expense e : expenses){
        // Compare categories
            if(e.getCategory().equalsIgnoreCase(category)){
                // Print matching expenses
                System.out.println(e);
                // Update found to true
                found = true;
            }
        }
        if(!found) System.out.println("No matches exist.");
        // If no matches exist, print a message
    }
    public void setMonthlyBudget(BigDecimal budget) {
        // Check whether budget is zero or negative
        if(budget.compareTo(BigDecimal.ZERO) <= 0){
            // If invalid, print an error message and return
            System.out.println("Budget must be positive.");
            return;
        }
        // Otherwise assign budget to monthlyBudget
        monthlyBudget = budget;
        // Print a success message
        System.out.println("Monthly Budget declared successfully");
    }
    public BigDecimal getRemainingBudget() {
        // Calculate current month's total expenses
        YearMonth currentMonth = YearMonth.now();
        BigDecimal total = BigDecimal.ZERO;
        for(Expense e : expenses){
            YearMonth expenseMonth = YearMonth.from(e.getDateTime());
            if(expenseMonth.equals(currentMonth)){
                total = total.add(e.getAmount());
            }
        }
        // Subtract expenses from monthlyBudget
        BigDecimal remaining = monthlyBudget.subtract(total);
        // Return remaining budget
        return remaining;
    }
}
