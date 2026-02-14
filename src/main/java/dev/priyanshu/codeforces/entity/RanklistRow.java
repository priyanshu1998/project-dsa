package dev.priyanshu.codeforces.entity;

import java.util.List;
import lombok.Data;

@Data
public class RanklistRow {
  Party party;
  Integer rank;
  Double points;
  Integer penalty;
  Integer successfulHackCount;
  Integer unsuccessfulHackCount;
  List<ProblemResult> problemResults;
  Integer lastSubmissionTimeSeconds;
}
