package com.mycompany.main;

public class Borrower {

    private String name;
    private int borrowedBookCount;

    public Borrower(String name) {
        this.name = name;
        borrowedBookCount = 0;
    }

    public String getName() {
        return name;
    }

    public int getBorrowedBookCount() {
        return borrowedBookCount;
    }

    

    

}
