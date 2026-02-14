package dev.priyanshu.codeforces.entity;

import lombok.Data;

@Data
public class RatingChange {
  Integer contestId;
  String contestName;
  String handle;
  Integer rank;
  Long ratingUpdateTimeSeconds;
  Integer oldRating;
  Integer newRating;
}
