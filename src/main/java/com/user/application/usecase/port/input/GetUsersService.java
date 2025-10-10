package com.user.application.usecase.port.input;

import com.user.infrastructure.controllers.response.UserResponse;
import java.util.List;

@FunctionalInterface
public interface GetUsersService {
    List<UserResponse> getUsers();
}
