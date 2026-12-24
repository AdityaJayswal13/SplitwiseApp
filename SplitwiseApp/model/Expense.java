package model;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public class Expense {
    private String expenseId;
    private BigDecimal amount;
    private String description;
    private User payer;

    private Map<User,BigDecimal> shares;

    public Expense(String expenseId, BigDecimal amount, String description, User payer, Map<User,BigDecimal> shares){
        if(expenseId==null || expenseId.isBlank()){
            throw new IllegalArgumentException("Expense ID is required.");
        }
        if(amount==null || amount.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        if(description==null || description.isBlank()){
            throw new IllegalArgumentException("Description cannot be blank.");
        }
        if(payer==null){
            throw new IllegalArgumentException("Payer cannot be null.");
        }
        if(shares==null || shares.isEmpty()){
            throw new IllegalArgumentException("Shares cannot be null or empty.");
        }
        this.expenseId = expenseId;
        this.amount = amount;
        this.description = description;
        this.payer = payer;
        this.shares = Collections.unmodifiableMap(new LinkedHashMap<>(shares));
    }
    //getters
    public String getExpenseId(){
        return this.expenseId;
    }
    public BigDecimal getAmount(){
        return this.amount;
    }
    public String getDescription(){
        return this.description;
    }
    public User getPayer(){
        return this.payer;
    }
    public Map<User,BigDecimal> getShares(){
        return this.shares;
    }
    
}
