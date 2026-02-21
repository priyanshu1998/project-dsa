package dev.priyanshu.codeforces.adapter.model;

import dev.priyanshu.codeforces.entity.ParticipantType;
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
  private String handles;
  private Integer from;
  private Integer submissions;
  private Boolean includeSources;

  private Boolean showUnofficial;
  private ParticipantType participantType;
  private String room;
}
