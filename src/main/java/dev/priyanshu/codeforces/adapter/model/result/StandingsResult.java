package dev.priyanshu.codeforces.adapter.model.result;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import dev.priyanshu.codeforces.entity.Contest;
import dev.priyanshu.codeforces.entity.Problem;
import dev.priyanshu.codeforces.entity.RanklistRow;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@JsonTypeName(ResultType.STANDINGS_RESULT)
public class StandingsResult extends CodeforcesResult {

  Contest contest;

  @JsonProperty("problems")
  List<Problem> problemList;

  @JsonProperty("rows")
  List<RanklistRow> ranklistRowList;
}
