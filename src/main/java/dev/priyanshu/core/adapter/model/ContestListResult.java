package dev.priyanshu.core.adapter.model;

import com.fasterxml.jackson.annotation.JsonTypeName;
import dev.priyanshu.codeforces.entity.Contest;
import dev.priyanshu.core.annotations.ResultAsList;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@JsonTypeName(ResultType.CONTEST_LIST)
public class ContestListResult extends CodeforcesResult {

  @ResultAsList List<Contest> data;
}
