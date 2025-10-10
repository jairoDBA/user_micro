package com.user.application.usecase.port.output;

import com.user.domain.model.User;

import java.util.List;

public interface UserPersistencePort {
    User getUser(Long userId);
    List<User> getUsers();
    User saveUser(User user);
    void deleteUser(Long id);
}
