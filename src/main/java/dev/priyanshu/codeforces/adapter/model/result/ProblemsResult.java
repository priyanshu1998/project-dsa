package dev.priyanshu.codeforces.adapter.model.result;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import dev.priyanshu.codeforces.entity.Problem;
import dev.priyanshu.codeforces.entity.ProblemStatistics;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@JsonTypeName(ResultType.PROBLEMS_RESULT)
public class ProblemsResult extends CodeforcesResult {

  @JsonProperty("problems")
  List<Problem> problemList;

  @JsonProperty("problemStatistics")
  List<ProblemStatistics> problemStatisticsList;
}
