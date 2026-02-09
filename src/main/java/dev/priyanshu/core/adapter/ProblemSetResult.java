package dev.priyanshu.core.adapter;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import dev.priyanshu.codeforces.entity.Problem;
import dev.priyanshu.codeforces.entity.ProblemStatistics;

import java.util.List;

@JsonTypeName(ProblemSetResult.PROBLEM_SET)
public class ProblemSetResult extends CodeforcesResult{
    public static final String PROBLEM_SET = "problemSet";

    @JsonProperty("problems")
    List<Problem> problemList;

    @JsonProperty("problemStatistics")
    List<ProblemStatistics> problemStatisticsList;
}
