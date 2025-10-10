package com.user.infrastructure.controllers;


import com.user.application.usecase.port.input.DeleteUserService;
import com.user.application.usecase.port.input.GetUsersService;
import com.user.application.usecase.port.input.GetUserService;
import com.user.application.usecase.port.input.RegisterUserService;
import com.user.domain.model.User;
import com.user.infrastructure.controllers.request.UserRequest;
import com.user.infrastructure.controllers.response.UserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private RegisterUserService registerUserService;

    @Autowired
    private GetUserService getUserService;

    @Autowired
    private GetUsersService getUsersService;

    @Autowired
    private DeleteUserService deleteUserService;

    @GetMapping(produces = "application/json")
    public ResponseEntity<UserResponse> getUser(Long userId) {
        UserResponse userResponse = getUserService.getUser(userId);

        return new ResponseEntity<>(userResponse, HttpStatus.OK);
    }

    @GetMapping(produces = "application/json")
    public ResponseEntity<List<UserResponse>> getUserList() {
        List<UserResponse> userList = getUsersService.getUsers();

        return new ResponseEntity<>(userList, HttpStatus.OK);
    }

    @PostMapping(produces = "application/json")
    public ResponseEntity<UserResponse> saveUpdateExpense(@RequestBody UserRequest userRequest) {

        UserResponse user = registerUserService.registerUser(userRequest);

        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{userId}")
    public void deleteUser(@PathVariable Long userId) {
        deleteUserService.deleteUser(userId);
    }
}
