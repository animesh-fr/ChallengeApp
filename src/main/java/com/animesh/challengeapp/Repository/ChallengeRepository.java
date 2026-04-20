package com.animesh.challengeapp.Repository;

import com.animesh.challengeapp.Model.Challenge;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ChallengeRepository extends JpaRepository<Challenge, Long> {
  Optional<Challenge> findByMonth(String month);
}
