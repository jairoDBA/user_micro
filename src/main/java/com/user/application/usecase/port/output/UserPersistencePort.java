package com.user.application.usecase.port.output;

import com.user.domain.model.UserResponse;

import java.util.List;

public interface UserPersistencePort {
    UserResponse getUser(Long userId);
    List<UserResponse> getUsersByHome(Long homeId);
    UserResponse saveUser(UserResponse user);
    void deleteUser(Long id);
}
