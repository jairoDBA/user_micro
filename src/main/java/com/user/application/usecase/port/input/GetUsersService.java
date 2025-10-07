package com.user.application.usecase.port.input;

import java.util.List;
import com.user.domain.model.UserResponse;

@FunctionalInterface
public interface GetUsersService {
    List<UserResponse> getUsers();
}
