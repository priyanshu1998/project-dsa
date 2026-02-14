package dev.priyanshu.core.adapter.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
  @JsonSubTypes.Type(value = ProblemSetResult.class, name = ResultType.PROBLEM_SET),
  @JsonSubTypes.Type(value = ContestListResult.class, name = ResultType.CONTEST_LIST)
})
public abstract class CodeforcesResult {}
