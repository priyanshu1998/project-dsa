package dev.priyanshu.core.adapter.model;

import java.util.List;
import lombok.Data;
import lombok.experimental.FieldNameConstants;

@Data
@FieldNameConstants
public class CodeforcesRequest {

  private List<String> tags;
  private String problemsetName;

  private Boolean gym;
  private String groupCode;

  private Integer count;
  private Integer maxCount;

  private Long contestId;
  private Boolean asManager;

  private String handle;
  private Integer from;
  private Integer submissions;
  private Boolean includeSources;
}
