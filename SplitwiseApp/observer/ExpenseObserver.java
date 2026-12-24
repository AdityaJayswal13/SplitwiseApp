package observer;

import model.Expense;

public interface ExpenseObserver {

    void onExpenseAdded(Expense expense);
}