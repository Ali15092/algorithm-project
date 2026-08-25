package com.mycompany.main;
import java.util.HashMap;
public class AVL {

    private Book mostBorrowed ;
    private int maxBorrow ;
    private HashMap<String,Integer> authorMap ;
    public AVL(){
        authorMap = new HashMap<>();
    }
    class Node {

        Book book;
        int height;
        Node left, right;

        Node(Book book) {
            left = right = null;
            this.book = book;
            height = 0;
        }
    }

    public int height(Node node) {
        return (node == null) ? -1 : node.height;
    }

    public int getBalance(Node node) {
        return (node == null) ? 0 : height(node.left) - height(node.right);
    }

    public void updateHeight(Node node) {
        node.height = 1 + Math.max(height(node.left), height(node.right));
    }

    public Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;
        x.right = y;
        y.left = T2;
        updateHeight(y);
        updateHeight(x);
        return x;
    }

    public Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;
        y.left = x;
        x.right = T2;
        updateHeight(x);
        updateHeight(y);
        return y;
    }

    public Node insert(Node node, Book book) {
        if (node == null) {
            return new Node(book);
        }
        if (book.getIsbn() < node.book.getIsbn()) {
            node.left = insert(node.left, book);
        } else if (book.getIsbn() > node.book.getIsbn()) {
            node.right = insert(node.right, book);
        } else {
            return node;
        }
        updateHeight(node);
        int balance = getBalance(node);
        if (balance > 1 && book.getIsbn() < node.left.book.getIsbn()) {
            return rightRotate(node);
        }
        if (balance < -1 && book.getIsbn() > node.right.book.getIsbn()) {
            return leftRotate(node);
        }
        if (balance > 1 && book.getIsbn() > node.left.book.getIsbn()) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        if (balance < -1 && book.getIsbn() < node.right.book.getIsbn()) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }
        return node;
    }

    public AVL.Node search (AVL.Node root , int isbn){ 
        if(root ==null) 
            return null; 
        if(root.book.getIsbn() == isbn) 
            return root; 
        else if (isbn < root.book.getIsbn()) 
            return search(root.left,isbn); 
        else 
            return search(root.right,isbn); 
    }
    
    public Node minValueNode(Node node) {
        Node current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    public Node delete(Node root, int isbn) {
        if (root == null) {
            return root;
        }
        if (isbn < root.book.getIsbn()) {
            root.left = delete(root.left, isbn);
        } else if (isbn > root.book.getIsbn()) {
            root.right = delete(root.right, isbn);
        } else {
            if ((root.left == null) && (root.right == null)) {
                return null;
            } else if ((root.left == null)) {
                return root.right;
            } else if ((root.right == null)) {
                return root.left;
            } else {
                Node temp = minValueNode(root.right);
                root.book = temp.book;
                root.right = delete(root.right,temp.book.getIsbn());
            }
        }
        if (root == null) {
            return root;
        }
        updateHeight(root);
        int balance = getBalance(root);
        if (balance > 1 && getBalance(root.left) >= 0) {
            return rightRotate(root);
        }
        if (balance > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }
        if (balance < -1 && getBalance(root.right) <= 0) {
            return leftRotate(root);
        }
        if (balance < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }
        return root;
    }
    
    public Book getMostBorrowed(Node root){
        mostBorrowed = null ;
        maxBorrow = 0;
        findMostBorrowed(root);
        return mostBorrowed;
    }
    public void findMostBorrowed(Node root){
        if(root == null)
            return;
        
        findMostBorrowed(root.left);
        if(root.book.getBorrowCount()>maxBorrow){
            maxBorrow = root.book.getBorrowCount();
            mostBorrowed = root.book;
        }
        findMostBorrowed(root.right);
    }
    
    
    public String getMostReadAuthor (Node root){
        authorMap.clear();
        collectAuthors(root);
        String bestAuthor = null ;
        int max = 0;
        for (String a : authorMap.keySet()){
            if(authorMap.get(a)>max){
                max = authorMap.get(a);
                bestAuthor=a;
            }
        }
        return bestAuthor ;
    }
    
    public void collectAuthors (Node root){
        if(root == null)
            return;
        collectAuthors(root.left);
        String author = root.book.getAuthor();
        int count = root.book.getBorrowCount();
        authorMap.put(author, authorMap.getOrDefault(author, 0)+count);
        
        collectAuthors(root.right);
    }
    
    public int countAvailableBooks (Node root){
        if(root==null)
            return 0 ;
        int count = 0;
        if(root.book.getCopies()>0)
            count++;
        count += countAvailableBooks(root.left);
        count += countAvailableBooks(root.right);
        return count ;
    }

}
