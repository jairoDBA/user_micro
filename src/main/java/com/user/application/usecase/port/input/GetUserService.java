package com.user.application.usecase.port.input;

import com.user.domain.model.UserResponse;

@FunctionalInterface
public interface GetUserService {
    UserResponse getUser(Long userId);
}
