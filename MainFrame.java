package app;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {
    private Library library;
    private DefaultTableModel booksModel;
    private DefaultTableModel membersModel;
    private JTextField tfBookTitle, tfBookAuthor, tfBookYear, tfBookIsbn;
    private JTextField tfMemberName, tfMemberId, tfMemberPhone;
    private JTextField tfBorrowIsbn, tfBorrowMemberId;

    public MainFrame(Library lib){
        super("Library Management System");
        this.library = lib;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800,600);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Books", createBooksPanel());
        tabs.addTab("Members", createMembersPanel());
        tabs.addTab("Borrow/Return", createBorrowPanel());
        tabs.addTab("About", createAboutPanel());

        add(tabs);
        refreshBooksTable();
        refreshMembersTable();
    }

    private JPanel createBooksPanel(){
        JPanel p = new JPanel(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(2,5,8,8));
        tfBookTitle = new JTextField();
        tfBookAuthor = new JTextField();
        tfBookYear = new JTextField();
        tfBookIsbn = new JTextField();
        JButton btnAdd = new JButton("Add Book");

        form.add(new JLabel("Title")); 
        form.add(new JLabel("Author")); 
        form.add(new JLabel("Year")); 
        form.add(new JLabel("ISBN")); 
        form.add(new JLabel(""));
        form.add(tfBookTitle); 
        form.add(tfBookAuthor); 
        form.add(tfBookYear); 
        form.add(tfBookIsbn); 
        form.add(btnAdd);

        btnAdd.addActionListener(e -> {
            String title = tfBookTitle.getText().trim();
            String author = tfBookAuthor.getText().trim();
            int year = 0;
            try{ year = Integer.parseInt(tfBookYear.getText().trim()); } 
            catch(Exception ex){ year = 0; }
            String isbn = tfBookIsbn.getText().trim();
            String msg = library.addBook(title, author, year, isbn);
            JOptionPane.showMessageDialog(this, msg);
            refreshBooksTable();
        });

        booksModel = new DefaultTableModel(new Object[]{"Title","Author","Year","ISBN","Status"},0){
            public boolean isCellEditable(int r,int c){ return false; }
        };
        JTable table = new JTable(booksModel);
        JScrollPane sp = new JScrollPane(table);

        JButton btnRemove = new JButton("Remove Selected");
        btnRemove.addActionListener(e -> {
            int r = table.getSelectedRow();
            if(r<0){ 
                JOptionPane.showMessageDialog(this, "Select a book first"); 
                return; 
            }
            String isbn = (String)table.getValueAt(r,3);
            String msg = library.removeBook(isbn);
            JOptionPane.showMessageDialog(this, msg);
            refreshBooksTable();
        });

        p.add(form, BorderLayout.NORTH);
        p.add(sp, BorderLayout.CENTER);
        p.add(btnRemove, BorderLayout.SOUTH);
        return p;
    }

    private JPanel createMembersPanel(){
        JPanel p = new JPanel(new BorderLayout());
        JPanel form = new JPanel(new GridLayout(2,4,8,8));
        tfMemberName = new JTextField();
        tfMemberId = new JTextField();
        tfMemberPhone = new JTextField();
        JButton btnAdd = new JButton("Add Member");

        form.add(new JLabel("Name")); 
        form.add(new JLabel("Member ID")); 
        form.add(new JLabel("Phone")); 
        form.add(new JLabel(""));
        form.add(tfMemberName); 
        form.add(tfMemberId); 
        form.add(tfMemberPhone); 
        form.add(btnAdd);

        btnAdd.addActionListener(e -> {
            String name = tfMemberName.getText().trim();
            String mid = tfMemberId.getText().trim();
            String phone = tfMemberPhone.getText().trim();
            String msg = library.addMember(name, mid, phone);
            JOptionPane.showMessageDialog(this, msg);
            refreshMembersTable();
        });

        membersModel = new DefaultTableModel(new Object[]{"Name","Member ID","Phone"},0){
            public boolean isCellEditable(int r,int c){ return false; }
        };
        JTable table = new JTable(membersModel);
        JScrollPane sp = new JScrollPane(table);

        p.add(form, BorderLayout.NORTH);
        p.add(sp, BorderLayout.CENTER);
        return p;
    }

    private JPanel createBorrowPanel(){
        JPanel p = new JPanel(new BorderLayout());
        JPanel top = new JPanel(new GridLayout(2,4,8,8));
        tfBorrowIsbn = new JTextField();
        tfBorrowMemberId = new JTextField();
        JButton btnBorrow = new JButton("Borrow");
        JButton btnReturn = new JButton("Return");

        top.add(new JLabel("Book ISBN")); 
        top.add(new JLabel("Member ID")); 
        top.add(new JLabel("")); 
        top.add(new JLabel(""));
        top.add(tfBorrowIsbn); 
        top.add(tfBorrowMemberId); 
        top.add(btnBorrow); 
        top.add(btnReturn);

        btnBorrow.addActionListener(e -> {
            String isbn = tfBorrowIsbn.getText().trim();
            String mid = tfBorrowMemberId.getText().trim();
            String msg = library.borrowBook(isbn, mid);
            JOptionPane.showMessageDialog(this, msg);
            refreshBooksTable();
        });

        btnReturn.addActionListener(e -> {
            String isbn = tfBorrowIsbn.getText().trim();
            String msg = library.returnBook(isbn);
            JOptionPane.showMessageDialog(this, msg);
            refreshBooksTable();
        });

        p.add(top, BorderLayout.NORTH);
        return p;
    }

    private JPanel createAboutPanel(){
        JPanel p = new JPanel(new BorderLayout());
        JTextArea ta = new JTextArea(
                "Library Management System\n" +
                "Login/Logout enabled\n" +
                "Data saved in /data folder"
        );
        ta.setEditable(false);
        p.add(new JScrollPane(ta), BorderLayout.CENTER);

        // LOGOUT BUTTON
        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> {
            dispose();
            List<User> u = FileStorage.loadUsers();
            new LoginFrame(u).setVisible(true);
        });

        p.add(btnLogout, BorderLayout.SOUTH);
        return p;
    }

    private void refreshBooksTable(){
        booksModel.setRowCount(0);
        List<Book> list = library.listBooks();
        for(Book b: list){
            booksModel.addRow(new Object[]{
                    b.getTitle(), 
                    b.getAuthor(), 
                    b.getYear()+"", 
                    b.getIsbn(), 
                    (b.isBorrowed()?"Borrowed":"Available")
            });
        }
    }

    private void refreshMembersTable(){
        membersModel.setRowCount(0);
        List<Member> list = library.listMembers();
        for(Member m: list){
            membersModel.addRow(new Object[]{
                    m.getName(), 
                    m.getMemberId(), 
                    m.getPhone()
            });
        }
    }
}
