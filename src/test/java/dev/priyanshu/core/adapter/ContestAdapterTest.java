package dev.priyanshu.core.adapter;

import dev.priyanshu.core.adapter.model.CodeforcesRequest;
import org.junit.jupiter.api.Test;

class ContestAdapterTest {

  @Test
  void contestList() {
    var adapter = new ContestAdapter();

    var req = new CodeforcesRequest();

    var catalog = adapter.getContests(req);
    System.out.println(catalog);
  }

  @Test
  void hackList() {
    var adapter = new ContestAdapter();

    var req = new CodeforcesRequest();
    req.setContestId(556L);
    var hacks = adapter.getHacks(req);

    System.out.println(hacks);
  }
}
