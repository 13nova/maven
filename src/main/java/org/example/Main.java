package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/users_db?serverTimezone=UTC";
        String user;
        String password;

        try(Scanner scanner = new Scanner(System.in);) {
            System.out.println("Авторизация: " + "\nДля доступа авторизируйтесь через консоль.");
            System.out.println("Введите логин: ");
            user = scanner.nextLine();
            System.out.println("Введите пароль:");
            password = scanner.nextLine();

            System.out.println("Подключение к локальной базе данных...");
        }

        try(Connection connection = DriverManager.getConnection(url, user, password)) {
            System.out.println("Подключение успешно установлено!");
            try (java.sql.Statement stmt = connection.createStatement()) {
                stmt.execute("TRUNCATE TABLE users");
                System.out.println("База данных очищена. Счетчик ID сброшен.");
            } catch (SQLException e) {
                System.err.println("Не удалось очистить базу: " + e.getMessage());
            }

            UserDao userDao = new JdbcUserDao(connection);

            System.out.println("Тестировка работы системы...");
            System.out.println("1. save()");
            User newUser = new User();
            if(userDao.findAll() == null) {

                newUser.setName("Павел");
                newUser.setEmail("13nova@mail.ru");
                userDao.save(newUser);

                System.out.println("Пользователь сохранён. Присвоенный ID: " + newUser.getId() + "\n");
                System.out.println("1. save() DONE");
            } else {
                System.out.println("Пользователь с id = 1 уже существует");
                userDao.deleteById(1);
                newUser.setName("Павел");
                newUser.setEmail("13nova@mail.ru");
                userDao.save(newUser);

                System.out.println("Пользователь сохранён. Присвоенный ID: " + newUser.getId() + "\n");
                System.out.println("1. save() DONE");
            }

            System.out.println("2.findById()");
            User foundUser = userDao.findById(newUser.getId());
            if (foundUser != null) {
                System.out.println("Пользователь найден: " + foundUser.getName() + " (" + foundUser.getEmail() + ")\n");
                System.out.println("2.findById() DONE");
            } else {
                System.out.println("Пользователь не найден");
            }
            System.out.println("3. update()");
            foundUser.setName("Павел Залогин");
            userDao.update(foundUser);

            User updateUser = userDao.findById(foundUser.getId());
            System.out.println("Имя после обновления: " + updateUser.getName());
            System.out.println("3. update() DONE");

            System.out.println("4. findAll()");
            User secondUser = new User();
            secondUser.setName("Ксения");
            secondUser.setEmail("svishney@mail.ru");
            userDao.save(secondUser);

            List<User> allUsers = userDao.findAll();
            System.out.println("Список всех пользователей в базе (всего: " + allUsers.size() + "):");
            for (User u : allUsers) {
                System.out.println(" ID:" + u.getId() + " | Имя " + u.getName() + "| Email: " + u.getEmail());
            }
            System.out.println("4. findAll() DONE");

            System.out.println("5. deleteById");
            userDao.deleteById(secondUser.getId());
            System.out.println("Пользователь с ID " + secondUser.getId() + " удалён.");
            User deletedUser = userDao.findById(secondUser.getId());
            System.out.println("Проверка после удаления: " +deletedUser + "\n");
            System.out.println("5. deleteById DONE");
            System.out.println("ALL DONE!");
        } catch (SQLException e) {
            System.err.println("Ошибка базы данных!");
            e.printStackTrace();
        }
    }
}