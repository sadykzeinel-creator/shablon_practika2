package practic2;

import java.util.ArrayList;
import java.util.List;

public class T1 {

    public static void main(String[] args) {
        UserManager manager = new UserManager();

        manager.addUser(new User("Иван", "ivan@example.com", "Admin"));
        manager.addUser(new User("Мария", "maria@example.com", "User"));

        System.out.println("--- Список после добавления ---");
        manager.printAllUsers();

        manager.updateUser(
                "maria@example.com",
                new User("Мария Иванова", "maria@new.com", "User")
        );

        System.out.println("\n--- Список после обновления ---");
        manager.printAllUsers();

        manager.removeUser("ivan@example.com");

        System.out.println("\n--- Итоговый список ---");
        manager.printAllUsers();
    }
}

// ===== User =====
class User {
    private String name;
    private String email;
    private String role;

    public User(String name, String email, String role) {
        this.name = name;
        this.email = email;
        this.role = role;
    }

    public String getEmail() { return email; }
    public String getName() { return name; }
    public String getRole() { return role; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setRole(String role) { this.role = role; }

    @Override
    public String toString() {
        return "User{name='" + name + "', email='" + email + "', role='" + role + "'}";
    }
}

// ===== UserManager =====
class UserManager {

    private final List<User> users = new ArrayList<>();

    private User findByEmail(String email) {
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return user;
            }
        }
        return null;
    }

    public void addUser(User user) {
        if (findByEmail(user.getEmail()) == null) {
            users.add(user);
        }
    }

    public void removeUser(String email) {
        User user = findByEmail(email);
        if (user != null) {
            users.remove(user);
        }
    }

    public void updateUser(String oldEmail, User newData) {
        User user = findByEmail(oldEmail);
        if (user != null) {
            user.setName(newData.getName());
            user.setEmail(newData.getEmail());
            user.setRole(newData.getRole()); // ✔ дұрыс
        }
    }

    public void printAllUsers() {
        if (users.isEmpty()) {
            System.out.println("Список пуст.");
        } else {
            users.forEach(System.out::println);
        }
    }
}