package com.mycompany.main;

public class BST {

    Node root;

    class Node {

        Book book;
        Node left, right;

        public Node(Book book) {
            this.book = book;
            this.left = this.right = null;

        }
    }

    public Node insert(Node root , Book book) {
       
        if (root == null) {
            return new Node(book);
        }
        if (book.getIsbn()<root.book.getIsbn()) {
            root.left = insert(root.left, book);
        } else {
            root.right = insert(root.right, book);
        }
        return root;
    }
    
    public Node search (Node root , int isbn){ 
        if(root ==null) 
            return null; 
        if(root.book.getIsbn() == isbn) 
            return root; 
        else if (isbn < root.book.getIsbn()) 
            return search(root.left,isbn); 
        else 
            return search(root.right,isbn); 
    } 
    
      public Node minElement(Node root){ 
    if(root.left!=null) 
       return minElement(root.left); 
    else 
       return root; 
    } 
      
    public Node delete (Node root,int isbn){ 
        if (root == null) 
           return null; 
         if(isbn < root.book.getIsbn()) 
            root.left = delete(root.left,isbn); 
        else if(isbn > root.book.getIsbn()) 
            root.right = delete(root.right,isbn); 
        else { 
           if(root.left==null && root.right==null) 
              return null; 
            else if (root.left==null) 
               return root.right; 
            else if (root.right ==null) 
               return root.left; 
             else { 
             Node min = minElement(root.right); 
             root.book = min.book; 
              root.right=delete(root.right,min.book.getIsbn()); 
                } 
            } 
    return root; 
      }
    
    public boolean updateCopies (Node root , int isbn , int newCopies){
        Node node = search(root, isbn);
        if(node == null)
            return false;
        
        node.book.setCopies(newCopies);
        return true ;
    }


 } 



