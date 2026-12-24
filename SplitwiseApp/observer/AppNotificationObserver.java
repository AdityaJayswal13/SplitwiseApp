package observer;

import model.Expense;
import model.User;

import java.math.BigDecimal;
import java.util.Map;

public class AppNotificationObserver implements ExpenseObserver {

    @Override
    public void onExpenseAdded(Expense expense) {

        System.out.println("\n--- APP NOTIFICATION ---");

        for (Map.Entry<User, BigDecimal> entry
                : expense.getShares().entrySet()) {

            System.out.println(
                "Hello " + entry.getKey().getName()
                + ", your share is ₹" + entry.getValue()
            );
        }
    }
}