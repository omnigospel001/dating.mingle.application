package com.dating.mingle.responses;

import lombok.Data;

@Data
public class ProfileResponse {
    private Long id;
    private Long userId;
    private String bio;
    private Integer age;
    private String gender;
    private String city;
    private String interests;
}

