package dev.priyanshu.codeforces.entity;

import com.fasterxml.jackson.annotation.JsonTypeName;
import dev.priyanshu.core.entity.BaseProblem;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.FieldNameConstants;

import java.util.List;


@Data
@EqualsAndHashCode(callSuper = false)
@FieldNameConstants
public class Problem extends BaseProblem {


    Integer contestId;
    String problemsetName;
    String index;
    String name;
    Double point;
    Integer rating;
    List<String> tags;
}
