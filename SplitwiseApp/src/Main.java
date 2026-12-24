package src;
import manager.ExpenseManager;
import model.User;
import model.Group;
import model.Expense;
import observer.AppNotificationObserver;
import observer.EmailObserver;
import calculator.BalanceCalculator;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        ExpenseManager manager =
                ExpenseManager.getInstance();

        System.out.println("===== SPLITWISE APPLICATION =====");

        // Create users
        User rahul = manager.createUser(
                "U101", "Rahul", "rahul@gmail.com");

        User amit = manager.createUser(
                "U102", "Amit", "amit@gmail.com");

        User priya = manager.createUser(
                "U103", "Priya", "priya@gmail.com");

        // Create group
        Group group = manager.createGroup(
                "G101", "Weekend Trip");

        // Add members
        manager.addUserToGroup("U101", "G101");
        manager.addUserToGroup("U102", "G101");
        manager.addUserToGroup("U103", "G101");

        // Register observers
        group.addObserver(new AppNotificationObserver());
        group.addObserver(new EmailObserver());

        // Store all expenses
        List<Expense> expenses = new java.util.ArrayList<>();

        // 1. Equal split
        expenses.add(manager.createExpense(
                "E101", "G101", "Dinner",
                new BigDecimal("1500"),
                "U101", "EQUAL", new HashMap<>()
        ));

        // 2. Exact split
        Map<User, BigDecimal> exact = new HashMap<>();
        exact.put(rahul, new BigDecimal("700"));
        exact.put(amit, new BigDecimal("500"));
        exact.put(priya, new BigDecimal("300"));

        expenses.add(manager.createExpense(
                "E102", "G101", "Hotel",
                new BigDecimal("1500"),
                "U102", "EXACT", exact
        ));

        // 3. Percentage split
        Map<User, BigDecimal> percentage = new HashMap<>();
        percentage.put(rahul, new BigDecimal("20"));
        percentage.put(amit, new BigDecimal("50"));
        percentage.put(priya, new BigDecimal("30"));

        expenses.add(manager.createExpense(
                "E103", "G101", "Travel",
                new BigDecimal("2000"),
                "U103", "PERCENTAGE", percentage
        ));

        // Calculate balances
        BalanceCalculator calculator = new BalanceCalculator();

        Map<User, BigDecimal> balances =
                calculator.calculateBalances(expenses);

        System.out.println("\n===== FINAL BALANCES =====");

        for (Map.Entry<User, BigDecimal> entry : balances.entrySet()) {

            System.out.println(
                    entry.getKey().getName()
                    + " : \u20B9" + entry.getValue()
            );
        }

        System.out.println("\n===== ALL TESTS EXECUTED =====");
    }
}
