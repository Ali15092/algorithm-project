
package com.mycompany.main;

import java.time.LocalDate ;

public class BorrowRecord {
    private int isbn ;
    private String borrowerName ;
    private LocalDate borrowDate ;
    private LocalDate returnDate ;

    public BorrowRecord(int isbn, String borrowerName, LocalDate borrowDate, LocalDate returnDate) {
        this.isbn = isbn;
        this.borrowerName = borrowerName;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
    }

    public int getIsbn() {
        return isbn;
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    
    
}
