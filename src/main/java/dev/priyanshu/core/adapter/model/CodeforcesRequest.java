package dev.priyanshu.core.adapter.model;

import java.util.List;
import lombok.Data;

@Data
public class CodeforcesRequest {

  private List<String> tags;
  private String problemsetName;

  private Boolean gym;
  private String groupCode;
}
