package dev.priyanshu.core.adapter.model;

import com.fasterxml.jackson.annotation.JsonTypeName;
import dev.priyanshu.codeforces.entity.Submission;
import dev.priyanshu.core.annotations.ResultAsList;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@JsonTypeName(ResultType.RECENT_ACTION_LIST)
public class RecentStatusResult extends CodeforcesResult {

  @ResultAsList List<Submission> data;
}
