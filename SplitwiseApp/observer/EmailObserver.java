package observer;

import model.Expense;

public class EmailObserver implements ExpenseObserver {

    @Override
    public void onExpenseAdded(Expense expense) {

        System.out.println("\n--- EMAIL NOTIFICATION ---");

        System.out.println(
            "New expense: " + expense.getDescription()
            + " | Amount: ₹" + expense.getAmount()
            + " | Paid by: " + expense.getPayer().getName()
        );
    }
}