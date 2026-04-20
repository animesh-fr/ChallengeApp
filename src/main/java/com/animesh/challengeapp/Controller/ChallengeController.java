package com.animesh.challengeapp.Controller;

import com.animesh.challengeapp.Helper.ApiResponse;
import com.animesh.challengeapp.Model.Challenge;
import com.animesh.challengeapp.Service.ChallengeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/challenges")
public class ChallengeController {

  private final ChallengeService challengeService;

  public ChallengeController(ChallengeService challengeService) {
    this.challengeService = challengeService;
  }

  @GetMapping
  public ResponseEntity<ApiResponse<List<Challenge>>> getAllChallenges() {
    List<Challenge> challenges = challengeService.getAllChallenges();
    return ResponseEntity
          .ok(new ApiResponse<>(true,
              challenges.isEmpty() ? "No Challenge Found" : "Challenges fetched",
              challenges.isEmpty() ? null : challenges));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Challenge>> getAllChallenges(@PathVariable Long id) {
    Challenge challenge = challengeService.getChallengeById(id);
    if (challenge != null) {
      return ResponseEntity.ok(
          new ApiResponse<>(true, "Challenge Fetched", challenge));
    } else {
      return ResponseEntity.status(404)
          .body(new ApiResponse<>(false, "Challenge Not Found", null));
    }
  }

  @GetMapping("/month/{month}")
  public ResponseEntity<ApiResponse<Challenge>> getAllChallengesChallenge(@PathVariable String month) {
    Challenge challenge = challengeService.getChallengeByMonth(month);

    if (challenge != null) {
      return ResponseEntity.ok(
          new ApiResponse<>(true, "Challenge Fetched by Month", challenge));
    } else {
      return ResponseEntity.status(404)
          .body(new ApiResponse<>(false, "Challenge not available", null));
    }
  }

  @PostMapping
  public ResponseEntity<ApiResponse<Challenge>> addChallenge(@RequestBody Challenge challenge) {
    Challenge newChallenge = challengeService.addNewChallenge(challenge);

      return ResponseEntity.status(201)
          .body(new ApiResponse<>
              (true, "New Challenge Created", newChallenge));

  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Challenge>> updateChallenge(@PathVariable Long id, @RequestBody Challenge challenge) {
    Challenge updated = challengeService.updateChallenge(id,challenge);

    if(updated != null) {
      return ResponseEntity.ok(
          new ApiResponse<>(true, "Challenge Updated", updated));

    }
    return ResponseEntity.status(404)
        .body(new ApiResponse<>(false, "Unable to find Challenge", null));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Void>> deleteChallenge(@PathVariable Long id) {
    boolean deleted =  challengeService.deleteChallenge(id);

    if(deleted)
      return ResponseEntity.ok(
          new ApiResponse<>(true, "Challenge Deleted", null));
    else {
      return ResponseEntity.status(404)
          .body(new ApiResponse<>(false, "Challenge Not Found", null));
    }
  }
}