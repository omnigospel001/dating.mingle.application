package com.dating.mingle.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "matches", uniqueConstraints = @UniqueConstraint(columnNames = {"user_a","user_b"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_a")
    private User a;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_b")
    private User b;

    private boolean active = true;
}
