package dev.priyanshu.core.adapter;

import static dev.priyanshu.core.adapter.model.CodeforcesRequest.Fields.asManager;
import static dev.priyanshu.core.adapter.model.CodeforcesRequest.Fields.contestId;
import static dev.priyanshu.core.adapter.model.CodeforcesRequest.Fields.groupCode;
import static dev.priyanshu.core.adapter.model.CodeforcesRequest.Fields.gym;

import dev.priyanshu.core.adapter.model.CodeforcesRequest;
import dev.priyanshu.core.adapter.model.CodeforcesResponse;
import dev.priyanshu.core.annotations.RequestParams;
import dev.priyanshu.core.mapper.CodeforcesResultMapperCatalog;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Optional;
import org.apache.hc.core5.http.URIScheme;
import org.apache.hc.core5.net.URIBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ContestAdapter extends CodeforcesRESTAdapter {
  private static final String CODEFORCES = "codeforces.com"; // host
  private static final String HACKS_API = "/api/contest.hacks";
  private static final String LIST_API = "/api/contest.list";
  private static final String RATING_CHANGES_API = "/api/contest.ratingChanges";
  private static final String STANDINGS_API = "/api/contest.standings";
  private static final String STATUS_API = "/api/contest.status";

  private static final Logger LOGGER = LoggerFactory.getLogger(ContestAdapter.class);

  private static URI getContestsURI(CodeforcesRequest request) throws URISyntaxException {
    LOGGER.trace("getContestsURI, request: {}", request);

    var builder =
        new URIBuilder().setScheme(URIScheme.HTTPS.getId()).setHost(CODEFORCES).setPath(LIST_API);
    Optional.ofNullable(request.getGym()).ifPresent(v -> builder.setParameter(gym, v.toString()));
    Optional.ofNullable(request.getGroupCode()).ifPresent(v -> builder.setParameter(groupCode, v));

    return builder.build();
  }

  private static URI getHacksURI(CodeforcesRequest request) throws URISyntaxException {
    LOGGER.trace("getHacksURI, request: {}", request);

    var builder =
        new URIBuilder().setScheme(URIScheme.HTTPS.getId()).setHost(CODEFORCES).setPath(HACKS_API);
    Optional.ofNullable(request.getContestId())
        .ifPresent(v -> builder.setParameter(contestId, String.valueOf(v)));
    Optional.ofNullable(request.getAsManager())
        .ifPresent(v -> builder.setParameter(asManager, v.toString()));
    return builder.build();
  }

  private static URI getRatingChangesURI(CodeforcesRequest request) throws URISyntaxException {
    LOGGER.trace("getRatingChangesURI, request: {}", request);

    var builder =
        new URIBuilder()
            .setScheme(URIScheme.HTTPS.getId())
            .setHost(CODEFORCES)
            .setPath(RATING_CHANGES_API);

    Optional.ofNullable(request.getContestId())
        .ifPresent(v -> builder.setParameter(contestId, String.valueOf(v)));

    return builder.build();
  }

  @RequestParams(optional = {gym, groupCode})
  public CodeforcesResponse getContests(CodeforcesRequest request) {
    try {
      var uri = getContestsURI(request);
      return invokeGetRequest(uri, CodeforcesResultMapperCatalog.CONTEST_LIST_API_MAPPER);
    } catch (URISyntaxException ex) {
      LOGGER.error(ex.getMessage());
      var errorResponse = new CodeforcesResponse();
      errorResponse.setStatus("500");
      return errorResponse;
    }
  }

  @RequestParams(
      required = {contestId},
      optional = {asManager})
  public CodeforcesResponse getHacks(CodeforcesRequest request) {
    try {
      var uri = getHacksURI(request);
      return invokeGetRequest(uri, CodeforcesResultMapperCatalog.HACK_LIST_API_MAPPER);
    } catch (URISyntaxException ex) {
      LOGGER.error(ex.getMessage());
      var errorResponse = new CodeforcesResponse();
      errorResponse.setStatus("500");
      return errorResponse;
    }
  }

  @RequestParams(required = {contestId})
  public CodeforcesResponse getRatingChanges(CodeforcesRequest request) {
    try {
      var uri = getRatingChangesURI(request);
      return invokeGetRequest(uri, CodeforcesResultMapperCatalog.RATING_CHANGES_API_MAPPER);
    } catch (URISyntaxException ex) {
      LOGGER.error(ex.getMessage());
      var errorResponse = new CodeforcesResponse();
      errorResponse.setStatus("500");
      return errorResponse;
    }
  }
}
