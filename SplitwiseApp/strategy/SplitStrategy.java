package strategy;
import java.util.Map;
import model.*;
import java.math.BigDecimal;
import java.util.List;
public interface SplitStrategy {
    Map<User, BigDecimal> splitExpense(
        BigDecimal Amount,
        List<User> members,
        Map<User, BigDecimal> input
    );
    
}
