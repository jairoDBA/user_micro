package com.user.application.usecase.port.input;

import com.user.domain.model.UserResponse;
import com.user.infrastructure.controllers.request.UserRequest;

@FunctionalInterface
public interface RegisterUserService {
    UserResponse registerUser(UserRequest userRequest);
}
