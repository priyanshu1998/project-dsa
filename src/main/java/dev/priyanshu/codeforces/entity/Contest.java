package dev.priyanshu.codeforces.entity;

import lombok.Data;

@Data
public class Contest {
  Integer id;
  String name;
  ContestType type;
  ContestPhase phase;
  Boolean frozen;
  Integer duringSeconds;
  Integer freezeDurationSeconds;
  Integer startTimeSeconds;
  Integer relativeTimeSeconds;
  String preparedBy;
  String websiteUrl;
  String description;
  Integer difficulty;
  String kind;
  String icpcRegion;
  String country;
  String city;
  String season;
}
