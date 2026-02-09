package dev.priyanshu.core.adapter;

import lombok.Data;

import java.util.List;

@Data
public class CodeforcesRequest {
    List<String> tags;
    String problemsetName;
}
