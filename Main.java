package app;

import java.util.*;

public class Main {
    public static void main(String[] args){
        List<User> users = FileStorage.loadUsers();

        // Nếu chưa có user => tạo user mặc định
        if(users.size() == 0){
            users.add(new User("admin","123"));
            FileStorage.saveUsers(users);
        }

        new LoginFrame(users).setVisible(true);
    }
}
