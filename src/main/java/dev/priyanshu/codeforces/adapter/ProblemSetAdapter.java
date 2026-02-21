package dev.priyanshu.codeforces.adapter;

import static dev.priyanshu.codeforces.adapter.model.CodeforcesRequest.Fields.count;
import static dev.priyanshu.codeforces.adapter.model.CodeforcesRequest.Fields.problemsetName;
import static dev.priyanshu.codeforces.adapter.model.CodeforcesRequest.Fields.tags;

import dev.priyanshu.codeforces.adapter.model.CodeforcesRequest;
import dev.priyanshu.codeforces.adapter.model.CodeforcesResponse;
import dev.priyanshu.codeforces.adapter.model.CodeforcesResultListResponse;
import dev.priyanshu.codeforces.entity.Submission;
import dev.priyanshu.codeforces.mapper.CodeforcesResultMapperCatalog;
import dev.priyanshu.core.annotations.RequestParams;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Optional;
import org.apache.hc.core5.http.URIScheme;
import org.apache.hc.core5.net.URIBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProblemSetAdapter extends CodeforcesRESTAdapter {
  private static final String CODEFORCES = "codeforces.com"; // host
  private static final String PROBLEMS_API = "/api/problemset.problems";
  private static final String RECENT_STATUS_API = "/api/problemset.recentStatus";

  private static final Logger LOGGER = LoggerFactory.getLogger(ProblemSetAdapter.class);

  private static URI getProblemsURI(CodeforcesRequest request) throws URISyntaxException {
    var builder =
        new URIBuilder()
            .setScheme(URIScheme.HTTPS.getId())
            .setHost(CODEFORCES)
            .setPath(PROBLEMS_API);

    if (!request.getTags().isEmpty())
      builder.setParameter(tags, String.join(",", request.getTags()));

    if (!request.getProblemsetName().isEmpty())
      builder.setParameter(problemsetName, request.getProblemsetName());

    return builder.build();
  }

  @RequestParams(optional = {tags, problemsetName})
  public CodeforcesResponse getProblems(CodeforcesRequest request) {

    try {
      var uri = getProblemsURI(request);
      return invokeGetRequest(uri, CodeforcesResultMapperCatalog.PROBLEMS_API_RESULT_MAPPER);
    } catch (URISyntaxException ex) {
      LOGGER.error(ex.getMessage());
      var errorResponse = new CodeforcesResponse();
      errorResponse.setStatus("500");
      return errorResponse;
    }
  }

  private static URI getRecentActionsURI(CodeforcesRequest request) throws URISyntaxException {

    var builder =
        new URIBuilder()
            .setScheme(URIScheme.HTTPS.getId())
            .setHost(CODEFORCES)
            .setPath(RECENT_STATUS_API);

    Optional.ofNullable(request.getMaxCount())
        .ifPresent(v -> builder.setParameter(count, String.valueOf(v)));
    Optional.ofNullable(request.getProblemsetName())
        .ifPresent(v -> builder.setParameter(count, problemsetName));
    return builder.build();
  }

  @RequestParams(
      required = {count},
      optional = {problemsetName})
  public CodeforcesResultListResponse<Submission> getRecentStatus(CodeforcesRequest request) {
    try {
      var uri = getRecentActionsURI(request);
      return invokeGetRequest(uri, Submission.class);
    } catch (URISyntaxException ex) {
      LOGGER.error(ex.getMessage());
      var errorResponse = new CodeforcesResultListResponse<Submission>();
      errorResponse.setStatus("500");
      return errorResponse;
    }
  }
}
