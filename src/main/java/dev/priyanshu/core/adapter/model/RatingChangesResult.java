package dev.priyanshu.core.adapter.model;

import com.fasterxml.jackson.annotation.JsonTypeName;
import dev.priyanshu.codeforces.entity.RatingChange;
import dev.priyanshu.core.annotations.ResultAsList;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@JsonTypeName(ResultType.RATING_CHANGE_LIST)
public class RatingChangesResult extends CodeforcesResult {

  @ResultAsList List<RatingChange> data;
}
