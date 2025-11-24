package com.dating.mingle.mappers;

import com.dating.mingle.entities.User;
import com.dating.mingle.responses.UserResponse;

public class UserMapper {

    public static UserResponse toResponse(User user) {
        if (user == null) return null;
        UserResponse userResponse = new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setEmail(user.getEmail());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        return userResponse;
    }
}
