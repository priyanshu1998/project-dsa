package dev.priyanshu.core.entity.leetcode;

import com.fasterxml.jackson.annotation.JsonTypeName;
import dev.priyanshu.core.entity.BaseProblem;

import java.util.List;

@JsonTypeName(LeetcodeCodeforcesProblem.LEETCODE_PROB)
public class LeetcodeCodeforcesProblem extends BaseProblem {
    public static final String LEETCODE_PROB = "leetcode_prob";

    List<String> companies;
    List<String> topics;
}
