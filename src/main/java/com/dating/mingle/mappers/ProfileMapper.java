package com.dating.mingle.mappers;

import com.dating.mingle.entities.Profile;
import com.dating.mingle.requests.ProfileRequest;
import com.dating.mingle.responses.ProfileResponse;

public class ProfileMapper {

    public static ProfileResponse toResponse(Profile profile) {

        if (profile == null) return null;
        ProfileResponse profileResponse = new ProfileResponse();
        profileResponse.setId(profile.getId());
        profileResponse.setUserId(profile.getUser().getId());
        profileResponse.setBio(profile.getBio());
        profileResponse.setAge(profile.getAge());
        profileResponse.setGender(profile.getGender());
        profileResponse.setCity(profile.getCity());
        profileResponse.setInterests(profile.getInterests());
        return profileResponse;
    }

    public static void updateFromRequest(ProfileRequest req, Profile profile) {
        profile.setBio(req.getBio());
        profile.setAge(req.getAge());
        profile.setGender(req.getGender());
        profile.setCity(req.getCity());
        profile.setInterests(req.getInterests());
    }

}
