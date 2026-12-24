package calculator;

import model.Expense;
import model.User;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BalanceCalculator {

    public Map<User, BigDecimal> calculateBalances(
            List<Expense> expenses) {

        Map<User, BigDecimal> balances = new HashMap<>();

        for (Expense expense : expenses) {

            User payer = expense.getPayer();

            balances.put(
                    payer,
                    balances.getOrDefault(payer, BigDecimal.ZERO)
                            .add(expense.getAmount())
            );

            for (Map.Entry<User, BigDecimal> entry
                    : expense.getShares().entrySet()) {

                User user = entry.getKey();
                BigDecimal share = entry.getValue();

                balances.put(
                        user,
                        balances.getOrDefault(user, BigDecimal.ZERO)
                                .subtract(share)
                );
            }
        }

        return balances;
    }
}