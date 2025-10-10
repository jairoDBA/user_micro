package com.user.infrastructure.mappers;

import com.user.domain.model.User;
import com.user.infrastructure.controllers.request.UserRequest;
import com.user.infrastructure.entities.UserEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
     User requestToUser(UserRequest userRequest);
     com.user.infrastructure.controllers.response.UserResponse userToResponse(User user);

     UserEntity toEntity(User user);
     User entityToUser(UserEntity userEntity);

     List<com.user.infrastructure.controllers.response.UserResponse> usersToResponses(List<User> users);
     List<User> entitiesToUsers(List<UserEntity> userEntities);
}
