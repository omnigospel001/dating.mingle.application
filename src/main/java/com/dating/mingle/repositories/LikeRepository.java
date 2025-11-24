package com.dating.mingle.repositories;

import com.dating.mingle.entities.Like;
import com.dating.mingle.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LikeRepository extends JpaRepository<Like, Long> {
    Optional<Like> findByFromAndTo(User from, User to);
}

