package dev.priyanshu.codeforces.adapter.model.result;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
  @JsonSubTypes.Type(value = ProblemsResult.class, name = ResultType.PROBLEMS_RESULT),
  @JsonSubTypes.Type(value = StandingsResult.class, name = ResultType.STANDINGS_RESULT),
})
public abstract class CodeforcesResult {}
