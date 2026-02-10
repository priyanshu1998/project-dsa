package dev.priyanshu.core.adapter;

import java.util.List;
import lombok.Data;

@Data
public class CodeforcesRequest {
  List<String> tags;
  String problemsetName;
}
