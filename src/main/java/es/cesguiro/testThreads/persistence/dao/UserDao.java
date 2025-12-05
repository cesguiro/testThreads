package es.cesguiro.testThreads.persistence.dao;

import es.cesguiro.testThreads.domain.model.User;

import java.util.List;

public interface UserDao {

    List<User> findAll();
}
