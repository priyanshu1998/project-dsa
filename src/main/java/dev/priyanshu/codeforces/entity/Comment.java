package dev.priyanshu.codeforces.entity;

import lombok.Data;

@Data
public class Comment {
  Integer id;
  Long creationTimeSeconds;
  String commentatorHandle;
  String locale;
  String text;
  Integer parentCommentId;
  Integer rating;
}
