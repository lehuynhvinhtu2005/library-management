package app;

public class Book {
    private String title;
    private String author;
    private int year;
    private String isbn;
    private boolean borrowed;

    public Book(String title, String author, int year, String isbn) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.isbn = isbn;
        this.borrowed = false;
    }

    Book(String title, String author, int year, String bn, boolean b) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public String getTitle() { 
        return title; 
    }

    public String getAuthor() { 
        return author; 
    }

    public int getYear() { 
        return year; 
    }

    public String getIsbn() { 
        return isbn; 
    }

    public boolean isBorrowed() { 
        return borrowed; 
    }

    public void borrow() { 
        borrowed = true; 
    }

    public void giveBack() { 
        borrowed = false; 
    }

    @Override
    public String toString() {
        return title + "|" + author + "|" + year + "|" + isbn + "|" + (borrowed ? "1" : "0");
    }

    public static Book fromString(String line) {
        String[] p = line.split("\\|");
        if (p.length < 5) return null;

        try {
            Book b = new Book(p[0], p[1], Integer.parseInt(p[2]), p[3]);
            if ("1".equals(p[4])) b.borrow();
            return b;

        } catch (Exception e) {
            return null;
        }
    }

    void setBorrowed(boolean b) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
