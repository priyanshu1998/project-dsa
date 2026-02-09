package dev.priyanshu.core.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

@Data
public abstract class BaseProblem {
    @JsonIgnore
    String link;
}
