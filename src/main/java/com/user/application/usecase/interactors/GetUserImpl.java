package com.user.application.usecase.interactors;

import com.user.application.usecase.port.input.GetUserService;
import com.user.application.usecase.port.output.UserPersistencePort;
import com.user.domain.model.User;
import com.user.infrastructure.controllers.response.UserResponse;
import com.user.infrastructure.mappers.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;

public class GetUserImpl implements GetUserService {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserPersistencePort userPersistencePort;

    @Override
    public UserResponse getUser(Long userId) {
        User user = userPersistencePort.getUser(userId);
        return userMapper.userToResponse(user);
    }
}
