package com.mycompany.utspbo;

public class User {
    private final int id;
    private final String email;
    private final String password;
    
    private static final String TABLE = "user";

    public User(int id, String email, String password) {
        this.id = id;
        this.email = email;
        this.password = password;
    }
    
    public void index() {
        System.out.println("SELECT * FROM " + TABLE);
    }
    
    public void create() {
        System.out.println("INSERT INTO " + TABLE + " (id, email, password) VALUES (?, ?, ?)");
    }
    
    public void store() {
        System.out.println("INSERT INTO " + TABLE + " (id, email, password) VALUES (" + id + ", '" + email + "', '" + password + "')");
    }
    
    public void edit() {
        System.out.println("UPDATE " + TABLE + " SET email='" + email + "', password='" + password + "' WHERE id=" + id);
    }
    
    public void update() {
        System.out.println("UPDATE " + TABLE + " SET email='" + email + "', password='" + password + "' WHERE id=" + id);
    }
    
    public void destroy() {
        System.out.println("DELETE FROM " + TABLE + " WHERE id=" + id);
    }
}