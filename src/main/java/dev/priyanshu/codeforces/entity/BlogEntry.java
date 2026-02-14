package dev.priyanshu.codeforces.entity;

import lombok.Data;

@Data
public class BlogEntry {
  Integer id;
  String originalLocale;
  Integer creationTimeSeconds;
  String authorHandle;
  String title;
  String content;
  String locale;
  String modificationTimeSeconds;
  Boolean allowViewHistory;
  String tags;
  Integer rating;
}
