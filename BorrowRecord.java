package app;

public class BorrowRecord {
    private String isbn;
    private String memberId;

    public BorrowRecord(String isbn, String memberId) {
        this.isbn = isbn;
        this.memberId = memberId;
    }

    public String getIsbn() { 
        return isbn; 
    }

    public String getMemberId() { 
        return memberId; 
    }

    @Override
    public String toString() {
        return isbn + "|" + memberId;
    }

    public static BorrowRecord fromString(String line) {
        String[] p = line.split("\\|");
        if (p.length < 2) return null;
        return new BorrowRecord(p[0], p[1]);
    }
}
