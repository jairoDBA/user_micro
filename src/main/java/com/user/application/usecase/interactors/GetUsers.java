package com.user.application.usecase.interactors;

import com.user.application.usecase.port.input.GetUsersService;
import com.user.application.usecase.port.output.UserPersistencePort;
import com.user.domain.model.User;
import com.user.infrastructure.controllers.response.UserResponse;
import com.user.infrastructure.mappers.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class GetUsers implements GetUsersService {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserPersistencePort userPersistencePort;

    @Override
    public List<UserResponse> getUsers() {
        List<User> userList = userPersistencePort.getUsers();
        return userMapper.usersToResponses(userList);
    }
}
