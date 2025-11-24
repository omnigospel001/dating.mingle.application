package com.dating.mingle.repositories;

import com.dating.mingle.entities.Match;
import com.dating.mingle.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MatchRepository extends JpaRepository<Match, Long> {
    Optional<Match> findByAAndB(User a, User b);
}

