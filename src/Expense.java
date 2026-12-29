import java.math.BigDecimal;
import java.time.LocalDateTime;
public class Expense{
    private int id;
    private String category;
    private BigDecimal amount;
    private String description;
    private LocalDateTime dateTime;
    public Expense(int id, String category, BigDecimal amount, String description){
        this.id = id;
        this.category = category;
        this.amount = amount;
        this.description = description;
        this.dateTime = LocalDateTime.now();
    }
    public Expense(int id, String category, BigDecimal amount,
               String description, LocalDateTime dateTime) {
        this.id = id;
        this.category = category;
        this.amount = amount;
        this.description = description;
        this.dateTime = dateTime;
    }
    public int getId(){
        return id;
    }
    public String getCategory(){
        return category;
    }
    public BigDecimal getAmount(){
        return amount;
    }
    public String getDescription(){
        return description;
    }
    public LocalDateTime getDateTime(){
        return dateTime;
    }
    @Override
    public String toString(){
        return id + " | " + category + " | ₹" + amount 
                + " | " + description + " | " + dateTime;
    }
}