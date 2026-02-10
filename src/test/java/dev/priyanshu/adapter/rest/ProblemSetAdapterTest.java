package dev.priyanshu.adapter.rest;

import dev.priyanshu.core.adapter.CodeforcesRequest;
import dev.priyanshu.core.adapter.ProblemSetAdapter;
import java.util.List;
import org.junit.jupiter.api.Test;

class ProblemSetAdapterTest {

  @Test
  void getProblems() {
    var adapter = new ProblemSetAdapter();

    var req = new CodeforcesRequest();
    req.setTags(List.of());
    req.setProblemsetName("");

    var catalog = adapter.getProblems(req);
  }
}
