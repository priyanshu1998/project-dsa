package dev.priyanshu.codeforces.adapter.model;

import dev.priyanshu.codeforces.adapter.model.result.CodeforcesResult;
import lombok.Data;
import lombok.experimental.FieldNameConstants;

@Data
@FieldNameConstants
public class CodeforcesResponse {
  private String status;
  private String comment;
  private CodeforcesResult result;
}
