package com.dating.mingle.requests;

import lombok.Data;

@Data
public class ProfileRequest {
    private String bio;
    private Integer age;
    private String gender;
    private String city;
    private String interests;
}

