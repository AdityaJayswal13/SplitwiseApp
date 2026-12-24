package model;
public class User{
    private final String id;
    private final String name;
    private final String email;
    
    public User(String id, String name, String email){
        if(id==null || id.isBlank()){
            throw new IllegalArgumentException("User ID is required.");
        }
        if(name==null || name.isBlank()){
            throw new IllegalArgumentException("User name cannot be blank.");
        }
        this.id = id;
        this.name = name;
        this.email = email;
    }
    public String getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }
    public String getEmail(){
        return this.email;
    }
    
}