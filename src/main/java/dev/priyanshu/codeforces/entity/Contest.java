package dev.priyanshu.codeforces.entity;

enum ScoringType {
  CF,
  IOI,
  ICPC
}

enum ContestPhase {
  BEFORE,
  CODING,
  PENDING,
  PENDING_SYSTEM_TEST,
  FINISHED
}

public class Contest {
  Integer id;
  String name;
  ScoringType type;
  ContestPhase phase;
  Boolean frozen;
  Integer duringSeconds;
  Integer freezeDurationSeconds;
  Integer startTimeSeconds;
  Integer relativeTimeSeconds;
  String preparedBy;
  String websiteUrl;
  String description;
  Integer difficulty; // Integer. Can be absent. From 1 to 5. Larger number means more difficult
  // problems.
  String kind;
  String icpc;
  String country;
  String city;
  String season;
}
