package es.cesguiro.testThreads.domain.repository;

import es.cesguiro.testThreads.domain.model.User;

import java.util.List;

public interface UserRepository {

    List<User> getAll();
}
