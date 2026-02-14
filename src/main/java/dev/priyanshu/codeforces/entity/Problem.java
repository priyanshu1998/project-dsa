package dev.priyanshu.codeforces.entity;

import dev.priyanshu.core.entity.BaseProblem;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.FieldNameConstants;

@Data
@EqualsAndHashCode(callSuper = false)
@FieldNameConstants
public class Problem extends BaseProblem {

  Integer contestId;
  String problemsetName;
  String index;
  String name;
  ProblemType type;
  Double point;
  Integer rating;
  List<String> tags;
}
