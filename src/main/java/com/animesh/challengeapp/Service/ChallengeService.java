package com.animesh.challengeapp.Service;

import com.animesh.challengeapp.Model.Challenge;
import com.animesh.challengeapp.Repository.ChallengeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChallengeService {
  private Long id = 1L;

  @Autowired
  ChallengeRepository challengeRepository;

  public ChallengeService() {}

  // GET ALL CHALLENGES
  public List<Challenge> getAllChallenges() {
    return challengeRepository.findAll();
  }

  // GET CHALLENGE BY ID
  public Challenge getChallengeById(Long id) {
    return challengeRepository.findById(id)
        .orElse(null);
  }

  // GET ALL CHALLENGES BY MONTH
  public Challenge getChallengeByMonth(String month) {

    return challengeRepository.findByMonth(month)
        .orElse(null);
  }

  // ADD A NEW CHALLENGE
  public Challenge addNewChallenge(Challenge challenge) {
    challenge.setId(id++);
    return challengeRepository.save(challenge);
  }

  public Challenge updateChallenge(Long id, Challenge updatedChallenge) {
    return  challengeRepository.findById(id).map(existing -> {
        if(updatedChallenge.getMonth() != null)
          existing.setMonth(updatedChallenge.getMonth());
        if (updatedChallenge.getDescription() != null)
          existing.setDescription(updatedChallenge.getDescription());

        return challengeRepository.save(existing);
      }).orElse(null);
  }

  public boolean deleteChallenge(Long id) {
    if (challengeRepository.existsById(id)) {
      challengeRepository.deleteById(id);
      return true;
    } else return false;
  }
}