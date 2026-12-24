package factory;

import strategy.SplitStrategy;
import strategy.EqualSplitStrategy;
import strategy.ExactSplitStrategy;
import strategy.PercentageSplitStrategy;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class SplitStrategyFactory {

    private final Map<String, Supplier<SplitStrategy>> strategies;

    public SplitStrategyFactory() {

        strategies = new HashMap<>();

        strategies.put("EQUAL", EqualSplitStrategy::new);
        strategies.put("EXACT", ExactSplitStrategy::new);
        strategies.put("PERCENTAGE", PercentageSplitStrategy::new);
    }

    public SplitStrategy createStrategy(String type) {

        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException("Split type cannot be blank.");
        }

        Supplier<SplitStrategy> creator =
                strategies.get(type.toUpperCase());

        if (creator == null) {
            throw new IllegalArgumentException("Invalid split type: " + type);
        }

        return creator.get();
    }
}