package spring.com.spring_initializer.repository;

import spring.com.spring_initializer.model.User;

import java.util.List;

public interface AccountRepository {

    List<User> findUserById(Long id);


}
