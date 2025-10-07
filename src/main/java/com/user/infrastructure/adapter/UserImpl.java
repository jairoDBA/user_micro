package com.user.infrastructure.adapter;

import com.user.application.usecase.port.output.UserPersistencePort;
import com.user.domain.model.UserResponse;
import com.user.infrastructure.mappers.UserMapper;
import com.user.infrastructure.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserImpl implements UserPersistencePort {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMapper userMapper;

    @Override
    public UserResponse getUser(Long userId) {
        return null;
    }

    @Override
    public List<UserResponse> getUsersByHome(Long homeId) {
        return List.of();
    }

    @Override
    public UserResponse saveUser(UserResponse user) {
        return null;
    }

    @Override
    public void deleteUser(Long id) {

    }
}
