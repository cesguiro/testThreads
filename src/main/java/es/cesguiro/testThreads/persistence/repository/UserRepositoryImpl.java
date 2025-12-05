package es.cesguiro.testThreads.persistence.repository;

import es.cesguiro.testThreads.domain.model.User;
import es.cesguiro.testThreads.domain.repository.UserRepository;
import es.cesguiro.testThreads.persistence.dao.UserDao;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private final UserDao userDao;

    public UserRepositoryImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public List<User> getAll() {
        return userDao.findAll();
    }
}
