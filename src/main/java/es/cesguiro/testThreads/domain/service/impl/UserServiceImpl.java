package es.cesguiro.testThreads.domain.service.impl;

import es.cesguiro.testThreads.domain.model.User;
import es.cesguiro.testThreads.domain.repository.UserRepository;
import es.cesguiro.testThreads.domain.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> getAll() {
        return userRepository.getAll();
    }
}
