package com.user.infrastructure.mappers;

import com.user.domain.model.UserResponse;
import com.user.infrastructure.controllers.request.UserRequest;
import com.user.infrastructure.entities.UserEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
     UserResponse requestToUser(UserRequest userRequest);
     com.user.infrastructure.controllers.response.UserResponse userToResponse(UserResponse expense);

     UserEntity toEntity(UserResponse userResponse);
     UserResponse entityToUser(UserEntity userEntity);

     List<com.user.infrastructure.controllers.response.UserResponse> usersToResponses(List<UserResponse> users);
     List<UserResponse> entitiesToUsers(List<UserEntity> userEntities);
}
