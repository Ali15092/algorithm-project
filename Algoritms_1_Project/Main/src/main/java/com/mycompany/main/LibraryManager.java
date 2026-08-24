package com.mycompany.main;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.PriorityQueue;

public class LibraryManager {

    private BST bst;
    private BST.Node root;
    private AVL avl;
    private AVL.Node root_1;
    private ArrayList<BorrowRecord> borrowRecords;
    private PriorityQueue<WaitingRequest> waitingQueue ;
    private final int MAX_BORROW = 3;
    private HashMap<String,Integer> userBorrowCount ;


    public LibraryManager() {
        bst = new BST();
        avl = new AVL();
        root_1 = null ;
        root = null;
        borrowRecords = new ArrayList<>();
        waitingQueue = new PriorityQueue<>((a,b)-> Boolean.compare(b.isIsGraduate(), a.isIsGraduate()));
        userBorrowCount = new HashMap<>();
    }

    public void addBook_BST(Book book) {
        root = bst.insert(root, book);
    }

    public boolean deleteBook_BST(int isbn) {
        if (bst.search(root, isbn) == null) {
            return false;
        }
        root = bst.delete(root, isbn);
        return true;
    }

    public Book searchBook_BST(int isbn) {
        BST.Node result = bst.search(root, isbn);
        if (result == null) {
            return null;
        }
        return result.book;
    }
    
    public void addBook_AVL(Book book) {
        Book existing = searchBook_AVL(book.getIsbn());
        if(existing!=null){
            existing.setCopies(existing.getCopies()+book.getCopies());
        }
        else{
        root_1 = avl.insert(root_1, book);
        }
    }

    public boolean deleteBook_AVL(int isbn) {
        if (avl.search(root_1, isbn) == null) {
            return false;
        }
        root_1 = avl.delete(root_1, isbn);
        return true;
    }

    public Book searchBook_AVL(int isbn) {
        AVL.Node result = avl.search(root_1, isbn);
        if (result == null) {
            return null;
        }
        return result.book;
    }

    public void addBorrowRecord(int isbn, String name,LocalDate borrowDate, LocalDate returnDate) {
        BorrowRecord record = new BorrowRecord(isbn, name, borrowDate, returnDate);
        borrowRecords.add(record);
    }
    
    public BorrowRecord searchBorrowRecord (int isbn ){
        for (BorrowRecord r :borrowRecords){
            if(r.getIsbn()==isbn)
                return r;
        }
        return null;
    }
    public BorrowRecord searchBorrowRecord(int isbn, String userName) {
    for (BorrowRecord r : borrowRecords) {
        if (r.getIsbn() == isbn && 
            r.getBorrowerName().equals(userName) && 
            r.getReturnDate() == null) {  
            return r;
        }
    }
    return null;
}
    
    public boolean updateReturnDate(int isbn , LocalDate newDate){
        BorrowRecord r = searchBorrowRecord(isbn);
        if(r==null)
            return false;
        r.setReturnDate(newDate);
        return true;
    }
    
    public void addToWaitingQueue(int isbn , String name , boolean isGraduate){
        WaitingRequest request= new WaitingRequest(isbn, name, isGraduate);
        waitingQueue.add(request);
    }
    
    public WaitingRequest getNextResquest (){
        return waitingQueue.poll();
    }
    
    public boolean isWaitQueueEmpty(){
        return waitingQueue.isEmpty();
    }
    
    public boolean isBookAvailable(Book book) {
        return book!=null && book.getCopies() > 0;
    }

    public boolean canBorrow(String userName) {
        int count = userBorrowCount.getOrDefault(userName,0);
        return count< MAX_BORROW;
    }

    public boolean borrowBook(Book book, String userName,boolean isGraduate) {
        if (!isBookAvailable(book)) {
            addToWaitingQueue(book.getIsbn(), userName, isGraduate);
            return false;
        }
        if (!canBorrow(userName)) {
            return false;
        }
        book.decreasecopies();
        book.increaseBorrowcount();
        userBorrowCount.put(userName, userBorrowCount.getOrDefault(userName, 0)+1);
        borrowRecords.add(new BorrowRecord(book.getIsbn(), userName, java.time.LocalDate.now(),null));
        return true;
    }
    
    public void handleBorrowRequest (Book book , String userName , boolean isGraduate){
        if(!isBookAvailable(book)){
            waitingQueue.add(new WaitingRequest(book.getIsbn(), userName, isGraduate));
        }
    }

    public void returnBook(Book book, String userName) {
        BorrowRecord record = searchBorrowRecord(book.getIsbn(),userName);
        if(record==null)
            return;
        record.setReturnDate(java.time.LocalDate.now());
        book.increasecopies();
        int count = userBorrowCount.getOrDefault(userName,1);
        userBorrowCount.put(userName, count - 1);
    }
    
    public Book mostBorrowedBook (){
        return avl.getMostBorrowed(root_1);
    }
    
    public String mostReadAuthor(){
        return avl.getMostReadAuthor(root_1);
    }
    
    public int availableBooksCount(){
        return avl.countAvailableBooks(root_1);
    }

    

}
