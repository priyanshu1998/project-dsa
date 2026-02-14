package dev.priyanshu.codeforces.entity;

import lombok.Data;

@Data
public class HackMetadata {
  Boolean manual;
  String protocol;
  String verdict;
}
