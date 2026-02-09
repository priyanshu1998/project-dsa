package dev.priyanshu.core.adapter;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.experimental.FieldNameConstants;

@Data
@FieldNameConstants
public class CodeforcesResponse {
    String status;
    String comment;
    CodeforcesResult result;
}
