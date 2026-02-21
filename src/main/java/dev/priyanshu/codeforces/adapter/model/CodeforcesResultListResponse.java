package dev.priyanshu.codeforces.adapter.model;

import java.util.List;
import lombok.Data;

@Data
public class CodeforcesResultListResponse<T> {

  private String status;
  private String comment;
  private List<T> result;
}
