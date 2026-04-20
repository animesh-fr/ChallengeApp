package com.animesh.challengeapp.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Challenge {

  @Id
  private Long id;

  @Column(name = "challenge_month")
  private String month;

  private String description;

  public Challenge(Long id, String month, String description) {
    this.id = id;
    this.month = month;
    this.description = description;
  }
}
