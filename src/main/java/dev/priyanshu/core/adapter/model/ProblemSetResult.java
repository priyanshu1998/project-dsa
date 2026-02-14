package dev.priyanshu.core.adapter.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import dev.priyanshu.codeforces.entity.Problem;
import dev.priyanshu.codeforces.entity.ProblemStatistics;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@JsonTypeName(ResultType.PROBLEM_SET)
public class ProblemSetResult extends CodeforcesResult {

  @JsonProperty("problems")
  List<Problem> problemList;

  @JsonProperty("problemStatistics")
  List<ProblemStatistics> problemStatisticsList;
}
