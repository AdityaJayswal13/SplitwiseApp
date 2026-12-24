package strategy;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import model.User;

public class ExactSplitStrategy implements SplitStrategy {
    @Override
    public Map<User, BigDecimal> splitExpense(BigDecimal amount, List<User> members, Map<User, BigDecimal> input) {
        if(amount==null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        if (members == null || members.isEmpty()) {
            throw new IllegalArgumentException("Members list cannot be null or empty.");
        }
        if(input==null || input.isEmpty()){
            throw new IllegalArgumentException("Input map cannot be null or empty.");
        }
        if(input.size()!=members.size() || !input.keySet().equals(new java.util.HashSet<>(members))){
            throw new IllegalArgumentException("Provide Exact share for All group members only.");
        }
        Map<User, BigDecimal> shares = new LinkedHashMap<>();

        BigDecimal total = BigDecimal.ZERO;

        // Calculate total of individual shares
        for (User user : members) {

            BigDecimal share = input.get(user);

            if (share == null) {
                throw new IllegalArgumentException(
                    "Share cannot be null for " + user.getName()
                );
            }

            if (share.signum() < 0) {
                throw new IllegalArgumentException(
                    "Share cannot be negative."
                );
            }

            shares.put(user, share);

            total = total.add(share);
        }

        // Validate total shares
        if (total.subtract(amount).abs()
                .compareTo(new BigDecimal("0.01")) > 0) {

            throw new IllegalArgumentException(
                "Individual shares must equal the total expense amount."
            );
        }

        // Return shares
        return shares;


    }
    
}
