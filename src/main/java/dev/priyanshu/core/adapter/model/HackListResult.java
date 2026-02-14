package dev.priyanshu.core.adapter.model;

import com.fasterxml.jackson.annotation.JsonTypeName;
import dev.priyanshu.codeforces.entity.Hack;
import dev.priyanshu.core.annotations.ResultAsList;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@JsonTypeName(ResultType.HACK_LIST)
public class HackListResult extends CodeforcesResult {

  @ResultAsList List<Hack> data;
}
