package dev.priyanshu.codeforces.entity;

import lombok.Data;

@Data
public class Hack {
  Integer id;
  Long creationTimeSeconds;
  Party hacker;
  Party defender;
  Verdict verdict;
  Problem problem;
  String test;
  HackMetadata judgeProtocol;
}
