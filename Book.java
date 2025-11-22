package app;

public class Book {
    private String title;
    private String author;
    private int year;
    private String isbn;
    private boolean borrowed;

    // Constructor chính
    public Book(String title, String author, int year, String isbn) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.isbn = isbn;
        this.borrowed = false;
    }

    Book(String title, String author, int year, String isbn, boolean borrowed) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.isbn = isbn;
        this.borrowed = borrowed;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public String getIsbn() { return isbn; }
    public boolean isBorrowed() { return borrowed; }

    public void borrow() { borrowed = true; }
    public void giveBack() { borrowed = false; }

    void setBorrowed(boolean b) {
        this.borrowed = b;
    }

    @Override
    public String toString() {
        return title + "|" + author + "|" + year + "|" + isbn + "|" + (borrowed ? "1" : "0");
    }

    public static Book fromString(String line) {
        String[] p = line.split("\\|");
        if (p.length < 5) return null;
        try {
            boolean isBorrowed = "1".equals(p[4]);
            return new Book(p[0], p[1], Integer.parseInt(p[2]), p[3], isBorrowed);
        } catch (Exception e) {
            return null;
        }
    }
}
