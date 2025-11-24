package com.dating.mingle.services;

import com.dating.mingle.requests.ProfileRequest;
import com.dating.mingle.responses.ProfileResponse;

public interface ProfileService {
    ProfileResponse getMyProfile();
    ProfileResponse updateMyProfile(ProfileRequest request);
}

