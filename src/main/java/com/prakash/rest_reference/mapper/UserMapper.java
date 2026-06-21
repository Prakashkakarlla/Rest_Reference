package com.prakash.rest_reference.mapper;

import com.prakash.rest_reference.dto.UserDtos.UserResponse;
import com.prakash.rest_reference.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getStatus(),
                user.getCreatedAt()
        );
    }
}