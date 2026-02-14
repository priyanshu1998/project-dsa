package dev.priyanshu.codeforces.entity;

import lombok.Data;

@Data
public class Submission {
  Integer id;
  Integer contestId;
  Integer creationTimeSeconds;
  Integer relativeTimeSeconds;
  Problem problem;
  Party author;
  String programmingLanguage;
  SubmissionVerdict verdict;
  String testSet;
  Integer passedTestCount;
  Integer timeConsumedMillis;
  Integer memoryConsumedBytes;
  Double points;
}
