package com.dating.mingle.entities;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private String bio;
    private Integer age;
    private String gender;
    private String city;
    private String interests; // comma-separated or JSON in future
}

