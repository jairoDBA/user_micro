package com.user.application.usecase.port.input;


import com.user.infrastructure.controllers.response.UserResponse;

@FunctionalInterface
public interface GetUserService {
    UserResponse getUser(Long userId);
}
