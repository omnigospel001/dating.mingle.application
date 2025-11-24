package com.dating.mingle.servicesimpl;

import com.dating.mingle.entities.Profile;
import com.dating.mingle.entities.User;
import com.dating.mingle.mappers.ProfileMapper;
import com.dating.mingle.repositories.ProfileRepository;
import com.dating.mingle.repositories.UserRepository;
import com.dating.mingle.requests.ProfileRequest;
import com.dating.mingle.responses.ProfileResponse;
import com.dating.mingle.security.CustomUserDetails;
import com.dating.mingle.services.ProfileService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepository profileRepository;
    private final UserRepository userRepository;

    public ProfileServiceImpl(ProfileRepository profileRepository, UserRepository userRepository) {
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    @Override
    public ProfileResponse getMyProfile() {
        User user = getCurrentUser();
        Profile profile = profileRepository.findByUser(user).orElseGet(() -> {
            Profile newP = Profile.builder().user(user).build();
            return profileRepository.save(newP);
        });
        return ProfileMapper.toResponse(profile);
    }

    @Override
    @Transactional
    public ProfileResponse updateMyProfile(ProfileRequest request) {
        User user = getCurrentUser();
        Profile profile = profileRepository.findByUser(user).orElseGet(() -> Profile.builder().user(user).build());
        ProfileMapper.updateFromRequest(request, profile);
        var newProfile = profileRepository.save(profile);

        return ProfileMapper.toResponse(newProfile);
    }

    private User getCurrentUser() {
        CustomUserDetails details = (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return details.getUser();
    }
}

