package dev.priyanshu.core.adapter;

import dev.priyanshu.codeforces.adapter.ContestAdapter;
import dev.priyanshu.codeforces.adapter.model.CodeforcesRequest;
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

  @Test
  void ratingChangesList() {
    var adapter = new ContestAdapter();

    var req = new CodeforcesRequest();
    req.setContestId(556L);

    var ratingChanges = adapter.getRatingChanges(req);

    System.out.println(ratingChanges);
  }

  @Test
  void submissionStatusList() {
    var adapter = new ContestAdapter();

    var req = new CodeforcesRequest();
    req.setContestId(556L);
    req.setCount(10);

    var submissionStatusList = adapter.getSubmissionStatus(req);
    System.out.println(submissionStatusList);
  }

  @Test
  void contestStandingsResultSet() {
    var adapter = new ContestAdapter();

    var req = new CodeforcesRequest();
    req.setContestId(556L);
    req.setFrom(1);
    req.setCount(5);
    req.setShowUnofficial(true);

    var res = adapter.getContestStanding(req);
    System.out.println(res);
  }
}
