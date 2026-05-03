package com.mycompany.utspbo;

public class Penerbit {
    private final int id;
    private final String namaPenerbit;
    private final String alamatPenerbit;
    
    private static final String TABLE = "penerbit";

    public Penerbit(int id, String namaPenerbit, String alamatPenerbit) {
        this.id = id;
        this.namaPenerbit = namaPenerbit;
        this.alamatPenerbit = alamatPenerbit;
    }

    public int getId() {
        return id;
    }
    
    public void index() {
        System.out.println("SELECT * FROM " + TABLE);
    }
    
    public void create() {
        System.out.println("INSERT INTO " + TABLE + " (id, namaPenerbit, alamatPenerbit) VALUES (?, ?, ?)");
    }
    
    public void store() {
        System.out.println("INSERT INTO " + TABLE + " (id, namaPenerbit, alamatPenerbit) VALUES (" + id + ", '" + namaPenerbit + "', '" + alamatPenerbit + "')");
    }
    
    public void edit() {
        System.out.println("UPDATE " + TABLE + " SET namaPenerbit='" + namaPenerbit + "', alamatPenerbit='" + alamatPenerbit + "' WHERE id=" + id);
    }
    
    public void update() {
        System.out.println("UPDATE " + TABLE + " SET namaPenerbit='" + namaPenerbit + "', alamatPenerbit='" + alamatPenerbit + "' WHERE id=" + id);
    }
    
    public void destroy() {
        System.out.println("DELETE FROM " + TABLE + " WHERE id=" + id);
    }
}