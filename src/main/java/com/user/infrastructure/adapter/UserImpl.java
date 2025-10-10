package com.user.infrastructure.adapter;

import com.user.application.usecase.port.output.UserPersistencePort;
import com.user.domain.model.User;
import com.user.infrastructure.entities.UserEntity;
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
    public User getUser(Long userId) {
        UserEntity userEntity = userRepository.getReferenceById(userId);
        return userMapper.entityToUser(userEntity);
    }

    @Override
    public List<User> getUsers() {
        List<UserEntity> userEntities = userRepository.findAll();
        return userMapper.entitiesToUsers(userEntities);
    }

    @Override
    public User saveUser(User user) {
        UserEntity userEntity = userMapper.toEntity(user);
        UserEntity userSaved = userRepository.save(userEntity);
        return userMapper.entityToUser(userSaved);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
