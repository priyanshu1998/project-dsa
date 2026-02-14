package dev.priyanshu.codeforces.entity;

import lombok.Data;

@Data
public class ProblemStatistics {
  Integer contestId;
  String index;
  Integer solvedCount;
}
