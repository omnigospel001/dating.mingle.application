package com.dating.mingle.servicesimpl;

import com.dating.mingle.entities.User;
import com.dating.mingle.mappers.UserMapper;
import com.dating.mingle.repositories.UserRepository;
import com.dating.mingle.responses.UserResponse;
import com.dating.mingle.security.CustomUserDetails;
import com.dating.mingle.services.UserService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponse getCurrentUser() {
        CustomUserDetails details = (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = details.getUser();
        return UserMapper.toResponse(user);
    }
}

