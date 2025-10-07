package com.user.application.usecase.port.input;

@FunctionalInterface
public interface DeleteUserService {
    void deleteUser(Long userId);
}
