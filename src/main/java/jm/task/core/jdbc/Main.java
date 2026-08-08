package jm.task.core.jdbc;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserServiceImpl;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserServiceImpl userService = new UserServiceImpl();

        userService.createUsersTable();

        userService.saveUser("Sam", "Butler", (byte) 20);
        System.out.println("User с именем — Sam добавлен в базу данных");
        userService.saveUser("Bob", "Milton", (byte) 25);
        System.out.println("User с именем — Bob добавлен в базу данных");
        userService.saveUser("Tom", "Burthon", (byte) 30);
        System.out.println("User с именем — Tom добавлен в базу данных");
        userService.saveUser("Alex", "Miller", (byte) 35);
        System.out.println("User с именем — Alex добавлен в базу данных");

        List<User> users = userService.getAllUsers();
        for (User user : users) {
            System.out.println(user);
        }

        userService.cleanUsersTable();

        userService.dropUsersTable();



    }
}
