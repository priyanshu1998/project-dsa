package dev.priyanshu.codeforces.entity;

import lombok.Data;

@Data
public class ProblemResult {
  Double points;
  Integer penalty;
  Integer rejectedAttemptCount;
  ProblemResultType type;
  Long bestSubmissionTimeSeconds;
}
