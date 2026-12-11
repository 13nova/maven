package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        org.hibernate.cfg.Configuration configuration = new org.hibernate.cfg.Configuration();
        configuration.configure();

        try (EntityManagerFactory emf = configuration.buildSessionFactory();
        EntityManager em = emf.createEntityManager()) {

            em.getTransaction().begin();

            try {
                UserDao userDao = new HibernateUserDao(em);
                System.out.println("Начало теста Hibernate");

                User newUser = new User("Павел", "15nova@mail.ru");
                userDao.save(newUser);
                System.out.println("Сохранён: " + newUser);

                User foundUser = userDao.findById(newUser.getId());
                System.out.println("Найден: " + foundUser);

                if (foundUser != null) {
                    foundUser.setName("Павел Борисович");
                }
                System.out.println("Имя изменено в памяти. Hibernate сделает update при commit");

                List<User> allUsers = userDao.findAll();
                System.out.println("Все пользователи:");
                allUsers.forEach(System.out::println);

                userDao.deleteById(foundUser.getId());
                System.out.println("Удалён ID: " + foundUser.getId());

                em.getTransaction().commit();
                System.out.println("Транзакция успешно завершена!");

            }catch (Exception e) {
                em.getTransaction().rollback();
                System.err.println("Ошибка! Транзакция отменена");
                e.printStackTrace();
            }
        }
    }
}