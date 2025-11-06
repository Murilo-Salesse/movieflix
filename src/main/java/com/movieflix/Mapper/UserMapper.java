package com.movieflix.Mapper;

import com.movieflix.Controller.Request.UserRequest;
import com.movieflix.Controller.Response.UserResponse;
import com.movieflix.Entity.User;
import lombok.experimental.UtilityClass;

@UtilityClass
public class UserMapper {

    // Para MODEL
    public static User toUser(UserRequest userRequest) {

        return User
                .builder()
                .name(userRequest.name())
                .email(userRequest.email())
                .password(userRequest.password())
                .build();
    }

    // Para DTO
    public static UserResponse toUserResponse(User user) {

        return UserResponse
                .builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }
}
