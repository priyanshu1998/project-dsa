package dev.priyanshu.core.adapter.model;

import lombok.Data;
import lombok.experimental.FieldNameConstants;

@Data
@FieldNameConstants
public class CodeforcesResponse {
  private String status;
  private String comment;
  private CodeforcesResult result;
}
