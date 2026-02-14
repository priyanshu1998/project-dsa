package dev.priyanshu.codeforces.entity;

import lombok.Data;

@Data
public class RecentAction {
  Long timeSeconds;
  BlogEntry blogEntry;
  Comment comment;
}
