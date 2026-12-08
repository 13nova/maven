package org.example;

import java.util.List;

public  interface UserDao {
    User save(User user);
    User findById(int Id);
    List<User> findAll();
    void update(User user);
    void deleteById(int Id);

}
