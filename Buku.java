package com.mycompany.utspbo;

public class Buku {
    private final int id;
    private final String judul;
    private final String penulis;
    private  final int tahun;
    private  final Penerbit penerbit;
    
    private static final String TABLE = "buku";

    public Buku(int id, String judul, String penulis, int tahun, Penerbit penerbit) {
        this.id = id;
        this.judul = judul;
        this.penulis = penulis;
        this.tahun = tahun;
        this.penerbit = penerbit;
    }
    
    public void index() {
        System.out.println("SELECT * FROM " + TABLE);
    }
    
    public void create() {
        System.out.println("INSERT INTO " + TABLE + " (id, judul, penulis, tahun, id_penerbit) VALUES (?, ?, ?, ?, ?)");
    }
    
    public void store() {
        System.out.println("INSERT INTO " + TABLE + " (id, judul, penulis, tahun, id_penerbit) VALUES (" + id + ", '" + judul + "', '" + penulis + "', " + tahun + ", " + penerbit.getId() + ")");
    }
    
    public void edit() {
        System.out.println("UPDATE " + TABLE + " SET judul='" + judul + "', penulis='" + penulis + "', tahun=" + tahun + ", id_penerbit=" + penerbit.getId() + " WHERE id=" + id);
    }
    
    public void update() {
        System.out.println("UPDATE " + TABLE + " SET judul='" + judul + "', penulis='" + penulis + "', tahun=" + tahun + ", id_penerbit=" + penerbit.getId() + " WHERE id=" + id);
    }
    
    public void destroy() {
        System.out.println("DELETE FROM " + TABLE + " WHERE id=" + id);
    }
}