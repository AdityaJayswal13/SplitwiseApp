package model;

import java.util.*;

import observer.ExpenseObserver;


public class Group {
    private final String groupId;
    private final String groupName;
    private List<User> members;
    private List<Expense> expenses = new ArrayList<>();
    private List<ExpenseObserver> observers = new ArrayList<>();
    //constructor
    public Group(String groupId, String groupName){
        if(groupId==null || groupId.isBlank()){
            throw new IllegalArgumentException("Group ID is required.");
        }
        if(groupName==null || groupName.isBlank()){
            throw new IllegalArgumentException("Group name cannot be blank.");
        }
        this.groupId = groupId;
        this.groupName = groupName;
        this.members = new ArrayList<>();
    }

        public void addMember(User user){
            if(user==null){
                throw new IllegalArgumentException("User cannot be null.");
            }
            if(members.contains(user)){
                throw new IllegalArgumentException("User is already a member of the group.");
            }
            members.add(user);
    } 
    public void addObserver(ExpenseObserver observer) {

    if (observer == null) {
        throw new IllegalArgumentException("Observer cannot be null.");
    }

    if (!observers.contains(observer)) {
        observers.add(observer);
    }
}
public void addExpense(Expense expense) {

    if (expense == null) {
        throw new IllegalArgumentException("Expense cannot be null.");
    }

    expenses.add(expense);

    for (ExpenseObserver observer : observers) {
        observer.onExpenseAdded(expense);
    }
}
    public String getGroupId(){
        return this.groupId;
    }
    public String getGroupName(){
        return this.groupName;
    }
    public List<User> getMembers(){
        return List.copyOf(this.members);
    }
    
}
