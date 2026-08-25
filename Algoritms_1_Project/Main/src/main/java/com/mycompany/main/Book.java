
package com.mycompany.main;

public class Book {
    private int isbn ;
    private String title ;
    private String author ;
    private int copies ;
    private int borrowCount ;

    public Book(int isbn, String title, String author, int copies) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.copies = copies;
        borrowCount = 0 ;
    }

    public int getIsbn() {
        return isbn;
    }

    public void setIsbn(int isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public int getBorrowCount() {
        return borrowCount;
    }

    public void setBorrowCount(int borrowCount) {
        this.borrowCount = borrowCount;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getCopies() {
        return copies;
    }

    public void setCopies(int copies) {
        this.copies = copies;
    }
    
    public void increaseBorrowcount() {
        borrowCount++;
    }

    
    public void increasecopies() {
        copies++;
    }

    public void decreasecopies() {
        copies--;
    }

    @Override
    public String toString() {
        return "Book{" + "isbn=" + isbn + ", title=" + title + ", author=" + author + ", copies=" + copies + '}';
    }
   

}
