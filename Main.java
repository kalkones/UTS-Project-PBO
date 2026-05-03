package com.mycompany.utspbo;

public class Main {
    public static void main(String[] args) {
        
        User user;
        user = new User(1, "Fairuz@.Com", "password 123");
        user.index();
        user.store();
        user.update();
        user.destroy();
        
        Penerbit penerbit = new Penerbit(1, "Intan Pariwara", "Jl. Guntung Manggis");
        penerbit.index();
        penerbit.store();
        penerbit.update();
        penerbit.destroy();
        
        Buku buku = new Buku(1, "Belajar PBO Dari 0", "Muhammad Fairuz Nadhir Amrullah", 2024, penerbit);
        buku.index();
        buku.store();
        buku.update();
        buku.destroy();
    }
}