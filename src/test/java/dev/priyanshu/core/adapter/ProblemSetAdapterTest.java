package dev.priyanshu.core.adapter;

import dev.priyanshu.codeforces.adapter.ProblemSetAdapter;
import dev.priyanshu.codeforces.adapter.model.CodeforcesRequest;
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
    System.out.println(catalog);
  }

  @Test
  void getRecentStatus() {
    var adapter = new ProblemSetAdapter();

    var req = new CodeforcesRequest();
    req.setMaxCount(20);

    var recentStatus = adapter.getRecentStatus(req);
    System.out.println(recentStatus);
  }
}
