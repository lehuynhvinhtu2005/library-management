package app;

import java.util.*;
import java.io.*;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();

    public Library(){
        books = FileStorage.loadBooks();
        members = FileStorage.loadMembers();
    }

    public List<Book> listBooks(){ return books; }
    public List<Member> listMembers(){ return members; }

    public String addBook(String title,String author,int year,String isbn){
        for(Book b: books){
            if(b.getIsbn().equals(isbn))
                return "ISBN already exists!";
        }
        books.add(new Book(title,author,year,isbn,false));
        FileStorage.saveBooks(books);
        return "Book added!";
    }

    public String removeBook(String isbn){
        Book t = null;
        for(Book b: books){
            if(b.getIsbn().equals(isbn)){ t = b; break; }
        }
        if(t == null) return "Book not found";
        books.remove(t);
        FileStorage.saveBooks(books);
        return "Removed!";
    }

    public String addMember(String n,String id,String phone){
        for(Member m: members){
            if(m.getMemberId().equals(id))
                return "Member ID exists!";
        }
        members.add(new Member(n,id,phone));
        FileStorage.saveMembers(members);
        return "Member added!";
    }

    public String borrowBook(String isbn,String memberId){
        Book b = null;
        for(Book x: books){
            if(x.getIsbn().equals(isbn)){ b=x; break; }
        }
        if(b == null) return "Book not found";
        if(b.isBorrowed()) return "Already borrowed";

        b.setBorrowed(true);
        FileStorage.saveBooks(books);
        return "Borrowed!";
    }

    public String returnBook(String isbn){
        Book b = null;
        for(Book x: books){
            if(x.getIsbn().equals(isbn)){ b=x; break; }
        }
        if(b == null) return "Book not found";
        if(!b.isBorrowed()) return "Book was not borrowed";

        b.setBorrowed(false);
        FileStorage.saveBooks(books);
        return "Returned!";
    }
}
