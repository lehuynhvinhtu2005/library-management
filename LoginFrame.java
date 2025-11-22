package app;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class LoginFrame extends JFrame {
    private List<User> users;

    public LoginFrame(List<User> users){
        super("Login");
        this.users = users;

        setSize(350,180);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel p = new JPanel(new GridLayout(3,2,8,8));
        JTextField tfUser = new JTextField();
        JPasswordField tfPass = new JPasswordField();
        JButton btnLogin = new JButton("Login");

        p.add(new JLabel("Username"));
        p.add(tfUser);
        p.add(new JLabel("Password"));
        p.add(tfPass);
        p.add(new JLabel(""));
        p.add(btnLogin);

        add(p, BorderLayout.CENTER);

        btnLogin.addActionListener(e -> {
            String u = tfUser.getText().trim();
            String pw = new String(tfPass.getPassword()).trim();

            boolean ok = false;
            for(User x : users){
                if(x.getUsername().equals(u) && x.getPassword().equals(pw)){
                    ok = true; break;
                }
            }

            if(!ok){
                JOptionPane.showMessageDialog(this,"Invalid username/password.");
                return;
            }

            // Login success
            Library lib = new Library();
            dispose();
            new MainFrame(lib).setVisible(true);
        });
    }
}
