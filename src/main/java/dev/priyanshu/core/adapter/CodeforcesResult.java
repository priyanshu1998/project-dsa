package dev.priyanshu.core.adapter;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)@JsonSubTypes({
        @JsonSubTypes.Type(value = ProblemSetResult.class, name = ProblemSetResult.PROBLEM_SET),
})
public abstract class CodeforcesResult {

    @JsonGetter
    public String getType() {
        return ProblemSetResult.PROBLEM_SET;
    }
}
