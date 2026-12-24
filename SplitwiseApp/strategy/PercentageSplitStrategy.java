
package strategy;

import model.User;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.HashSet;


public class PercentageSplitStrategy implements SplitStrategy {

    @Override
    public Map<User, BigDecimal> splitExpense(
            BigDecimal amount,
            List<User> members,
            Map<User, BigDecimal> input) {

        // 1. Validate amount
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException(
                "Amount must be greater than zero."
            );
        }

        // 2. Validate group members
        if (members == null || members.isEmpty()) {
            throw new IllegalArgumentException(
                "Group must have at least one member."
            );
        }

        for (User user : members) {
            if (user == null) {
                throw new IllegalArgumentException(
                    "Group cannot contain null users."
                );
            }
        }

        // 3. Validate input
        if (input == null) {
            throw new IllegalArgumentException(
                "Percentage input cannot be null."
            );
        }

        if (input.size() != members.size()
                || !input.keySet().equals(new HashSet<>(members))) {
            throw new IllegalArgumentException(
                "Provide percentages for all group members only."
            );
        }

        // 4. Calculate total percentage
        BigDecimal totalPercentage = BigDecimal.ZERO;

        for (User user : members) {

            BigDecimal percentage = input.get(user);

            if (percentage == null || percentage.signum() < 0) {
                throw new IllegalArgumentException(
                    "Percentage cannot be null or negative."
                );
            }

            totalPercentage = totalPercentage.add(percentage);
        }

        // 5. Validate percentage total
        if (totalPercentage.subtract(new BigDecimal("100"))
                .abs()
                .compareTo(new BigDecimal("0.01")) > 0) {

            throw new IllegalArgumentException(
                "Percentages must sum to 100."
            );
        }

        // 6. Calculate individual shares
        Map<User, BigDecimal> shares = new LinkedHashMap<>();

        BigDecimal allocated = BigDecimal.ZERO;

        for (int i = 0; i < members.size(); i++) {

            User user = members.get(i);

            BigDecimal share;

            if (i == members.size() - 1) {

                share = amount.subtract(allocated);

            } else {

                share = amount.multiply(input.get(user))
                        .divide(totalPercentage, 2, RoundingMode.DOWN);
            }

            shares.put(user, share);

            allocated = allocated.add(share);
        }

        // 7. Return calculated shares
        return shares;
    }
}
