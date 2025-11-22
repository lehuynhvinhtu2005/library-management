package app;

import java.io.*;
import java.util.*;

public class FileStorage {
    private static final String BOOK_FILE = "data/books.txt";
    private static final String MEMBER_FILE = "data/members.txt";
    private static final String USER_FILE = "data/users.txt";

    public static List<Book> loadBooks(){
        List<Book> list = new ArrayList<>();
        try{
            BufferedReader br = new BufferedReader(new FileReader(BOOK_FILE));
            String line;
            while((line = br.readLine()) != null){
                Book b = Book.fromString(line);
                if(b != null) list.add(b);
            }
            br.close();
        }catch(Exception e){}
        return list;
    }

    public static void saveBooks(List<Book> list){
        try{
            PrintWriter pw = new PrintWriter(new FileWriter(BOOK_FILE));
            for(Book b: list){
                pw.println(b.toString());
            }
            pw.close();
        }catch(Exception e){}
    }

    public static List<Member> loadMembers(){
        List<Member> list = new ArrayList<>();
        try{
            BufferedReader br = new BufferedReader(new FileReader(MEMBER_FILE));
            String line;
            while((line = br.readLine()) != null){
                Member m = Member.fromString(line);
                if(m != null) list.add(m);
            }
            br.close();
        }catch(Exception e){}
        return list;
    }

    public static void saveMembers(List<Member> list){
        try{
            PrintWriter pw = new PrintWriter(new FileWriter(MEMBER_FILE));
            for(Member m: list){
                pw.println(m.toString());
            }
            pw.close();
        }catch(Exception e){}
    }

    // ---------- NEW: USERS ----------
    public static List<User> loadUsers(){
        List<User> list = new ArrayList<>();
        try{
            BufferedReader br = new BufferedReader(new FileReader(USER_FILE));
            String line;
            while((line = br.readLine()) != null){
                User u = User.fromString(line);
                if(u != null) list.add(u);
            }
            br.close();
        }catch(Exception e){}
        return list;
    }

    public static void saveUsers(List<User> list){
        try{
            PrintWriter pw = new PrintWriter(new FileWriter(USER_FILE));
            for(User u: list){
                pw.println(u.toString());
            }
            pw.close();
        }catch(Exception e){}
    }
}
