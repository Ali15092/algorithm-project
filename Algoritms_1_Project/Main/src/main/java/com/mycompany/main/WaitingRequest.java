
package com.mycompany.main;


public class WaitingRequest {
    private int isbn ;
    private String borrowerName ;
    private boolean isGraduate ;

    public WaitingRequest(int isbn, String borrowerName, boolean isGraduate) {
        this.isbn = isbn;
        this.borrowerName = borrowerName;
        this.isGraduate = isGraduate;
    }

    public int getIsbn() {
        return isbn;
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    public boolean isIsGraduate() {
        return isGraduate;
    }

    
    
}
