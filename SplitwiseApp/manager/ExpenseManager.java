
package manager;

import model.User;
import model.Group;
import model.Expense;

import factory.SplitStrategyFactory;
import strategy.SplitStrategy;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

public class ExpenseManager {

    // Singleton instance
    private static final ExpenseManager INSTANCE =
            new ExpenseManager();

    // Store all users
    private final Map<String, User> users = new HashMap<>();

    // Store all groups
    private final Map<String, Group> groups = new HashMap<>();

    // Store all expense IDs
    private final Set<String> expenseIds = new HashSet<>();

    // Split strategy factory
    private final SplitStrategyFactory strategyFactory =
            new SplitStrategyFactory();

    // Private constructor
    private ExpenseManager() {
    }

    // Get Singleton instance
    public static ExpenseManager getInstance() {
        return INSTANCE;
    }

    // Create user
    public User createUser(String id, String name, String email) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException(
                    "User ID cannot be blank."
            );
        }

        if (users.containsKey(id)) {
            throw new IllegalArgumentException(
                    "User already exists."
            );
        }

        User user = new User(id, name, email);

        users.put(id, user);

        return user;
    }

    // Create group
    public Group createGroup(String groupId, String groupName) {

        if (groupId == null || groupId.isBlank()) {
            throw new IllegalArgumentException(
                    "Group ID cannot be blank."
            );
        }

        if (groups.containsKey(groupId)) {
            throw new IllegalArgumentException(
                    "Group already exists."
            );
        }

        Group group = new Group(groupId, groupName);

        groups.put(groupId, group);

        return group;
    }

    // Add user to group
    public void addUserToGroup(String userId, String groupId) {

        User user = users.get(userId);
        Group group = groups.get(groupId);

        if (user == null) {
            throw new IllegalArgumentException(
                    "User not found."
            );
        }

        if (group == null) {
            throw new IllegalArgumentException(
                    "Group not found."
            );
        }

        group.addMember(user);
    }

    // Create expense
    public Expense createExpense(
            String expenseId,
            String groupId,
            String description,
            BigDecimal amount,
            String payerId,
            String splitType,
            Map<User, BigDecimal> input) {

        // Validate expense ID
        if (expenseId == null || expenseId.isBlank()) {
            throw new IllegalArgumentException(
                    "Expense ID cannot be blank."
            );
        }

        if (expenseIds.contains(expenseId)) {
            throw new IllegalArgumentException(
                    "Expense already exists."
            );
        }

        // Validate group
        Group group = groups.get(groupId);

        if (group == null) {
            throw new IllegalArgumentException(
                    "Group not found."
            );
        }

        // Validate payer
        User payer = users.get(payerId);

        if (payer == null) {
            throw new IllegalArgumentException(
                    "Payer not found."
            );
        }

        // Validate payer membership
        List<User> members = group.getMembers();

        if (!members.contains(payer)) {
            throw new IllegalArgumentException(
                    "Payer must be a group member."
            );
        }

        // Validate amount
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than zero."
            );
        }

        // Validate description
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException(
                    "Description cannot be blank."
            );
        }

        // Validate group members
        if (members.isEmpty()) {
            throw new IllegalArgumentException(
                    "Group must have at least one member."
            );
        }

        // Select split strategy
        SplitStrategy strategy =
                strategyFactory.createStrategy(splitType);

        // Calculate shares
        Map<User, BigDecimal> shares =
                strategy.splitExpense(amount, members, input);

        if (shares == null || shares.isEmpty()) {
            throw new IllegalArgumentException(
                    "Invalid expense shares."
            );
        }

        // Create expense
        Expense expense = new Expense(
                expenseId,
                amount,
                description,
                payer,
                shares
        );

        // Add expense to group and notify observers
        group.addExpense(expense);

        // Register expense ID only after successful addition
        expenseIds.add(expenseId);

        return expense;
    }
}
