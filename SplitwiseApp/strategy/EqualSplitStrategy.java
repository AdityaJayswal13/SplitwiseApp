package strategy;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import model.User;

public class EqualSplitStrategy implements SplitStrategy {
    @Override
    public Map<User, BigDecimal> splitExpense(BigDecimal Amount, List<User> members, Map<User, BigDecimal> input) {
        if (Amount==null || Amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        if (members == null || members.isEmpty()) {
            throw new IllegalArgumentException("Members list cannot be null or empty.");
        }
        for (User user : members) {
            if (user == null) {
                throw new IllegalArgumentException(
                    "Group cannot contain null users."
                );
            }
        }
        BigDecimal individualShare = Amount.divide(BigDecimal.valueOf(members.size()), BigDecimal.ROUND_HALF_UP);

        Map<User, BigDecimal> shares = new LinkedHashMap<>();
        BigDecimal allocated=BigDecimal.ZERO;
        for(int i=0;i<members.size();i++){
            User user= members.get(i);
            BigDecimal share;

            if(i==members.size()-1){
                share=Amount.subtract(allocated);
            }else{
                share=individualShare;
            }
            shares.put(user, share);
            allocated=allocated.add(share);

        }
        return shares;
        
    }
    
}
