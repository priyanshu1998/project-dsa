package dev.priyanshu.codeforces.adapter;

import static dev.priyanshu.codeforces.adapter.model.CodeforcesRequest.Fields.asManager;
import static dev.priyanshu.codeforces.adapter.model.CodeforcesRequest.Fields.contestId;
import static dev.priyanshu.codeforces.adapter.model.CodeforcesRequest.Fields.count;
import static dev.priyanshu.codeforces.adapter.model.CodeforcesRequest.Fields.from;
import static dev.priyanshu.codeforces.adapter.model.CodeforcesRequest.Fields.groupCode;
import static dev.priyanshu.codeforces.adapter.model.CodeforcesRequest.Fields.gym;
import static dev.priyanshu.codeforces.adapter.model.CodeforcesRequest.Fields.handle;
import static dev.priyanshu.codeforces.adapter.model.CodeforcesRequest.Fields.handles;
import static dev.priyanshu.codeforces.adapter.model.CodeforcesRequest.Fields.includeSources;
import static dev.priyanshu.codeforces.adapter.model.CodeforcesRequest.Fields.participantType;
import static dev.priyanshu.codeforces.adapter.model.CodeforcesRequest.Fields.room;
import static dev.priyanshu.codeforces.adapter.model.CodeforcesRequest.Fields.showUnofficial;

import dev.priyanshu.codeforces.adapter.model.CodeforcesRequest;
import dev.priyanshu.codeforces.adapter.model.CodeforcesResponse;
import dev.priyanshu.codeforces.adapter.model.CodeforcesResultListResponse;
import dev.priyanshu.codeforces.entity.Contest;
import dev.priyanshu.codeforces.entity.Hack;
import dev.priyanshu.codeforces.entity.RatingChange;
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

  private static URI getSubmissionStatusURI(CodeforcesRequest request) throws URISyntaxException {
    LOGGER.trace("getSubmissionStatusURI, request: {}", request);

    var builder =
        new URIBuilder().setScheme(URIScheme.HTTPS.getId()).setHost(CODEFORCES).setPath(STATUS_API);

    Optional.of(request.getContestId())
        .ifPresent(v -> builder.setParameter(contestId, String.valueOf(v)));

    Optional.ofNullable(request.getAsManager())
        .ifPresent(v -> builder.setParameter(asManager, String.valueOf(v)));

    Optional.ofNullable(request.getHandle()).ifPresent(v -> builder.setParameter(handle, v));

    Optional.ofNullable(request.getFrom())
        .ifPresent(v -> builder.setParameter(from, String.valueOf(v)));

    Optional.ofNullable(request.getIncludeSources())
        .ifPresent(v -> builder.setParameter(includeSources, String.valueOf(v)));

    return builder.build();
  }

  private static URI getContestStandingsURI(CodeforcesRequest request) throws URISyntaxException {
    LOGGER.trace("getContestStandingsURI, request: {}", request);

    var builder =
        new URIBuilder()
            .setScheme(URIScheme.HTTPS.getId())
            .setHost(CODEFORCES)
            .setPath(STANDINGS_API);

    Optional.of(request.getContestId())
        .ifPresent(v -> builder.setParameter(contestId, String.valueOf(v)));

    Optional.ofNullable(request.getAsManager())
        .ifPresent(v -> builder.setParameter(asManager, String.valueOf(v)));

    Optional.ofNullable(request.getFrom())
        .ifPresent(v -> builder.setParameter(from, String.valueOf(v)));

    Optional.ofNullable(request.getCount())
        .ifPresent(v -> builder.setParameter(count, String.valueOf(v)));

    Optional.ofNullable(request.getHandles()).ifPresent(v -> builder.setParameter(handles, v));

    Optional.ofNullable(request.getRoom()).ifPresent(v -> builder.setParameter(room, v));

    Optional.ofNullable(request.getShowUnofficial())
        .ifPresent(v -> builder.setParameter(showUnofficial, String.valueOf(v)));

    Optional.ofNullable(request.getParticipantType())
        .ifPresent(v -> builder.setParameter(participantType, String.valueOf(v)));

    return builder.build();
  }

  @RequestParams(optional = {gym, groupCode})
  public CodeforcesResultListResponse<Contest> getContests(CodeforcesRequest request) {
    try {
      var uri = getContestsURI(request);
      return invokeGetRequest(uri, Contest.class);
    } catch (URISyntaxException ex) {
      LOGGER.error(ex.getMessage());
      var errorResponse = new CodeforcesResultListResponse<Contest>();
      errorResponse.setStatus("500");
      return errorResponse;
    }
  }

  @RequestParams(
      required = {contestId},
      optional = {asManager})
  public CodeforcesResultListResponse<Hack> getHacks(CodeforcesRequest request) {
    try {
      var uri = getHacksURI(request);
      return invokeGetRequest(uri, Hack.class);
    } catch (URISyntaxException ex) {
      LOGGER.error(ex.getMessage());
      var errorResponse = new CodeforcesResultListResponse<Hack>();
      errorResponse.setStatus("500");
      return errorResponse;
    }
  }

  @RequestParams(required = {contestId})
  public CodeforcesResultListResponse<RatingChange> getRatingChanges(CodeforcesRequest request) {
    try {
      var uri = getRatingChangesURI(request);
      return invokeGetRequest(uri, RatingChange.class);
    } catch (URISyntaxException ex) {
      LOGGER.error(ex.getMessage());
      var errorResponse = new CodeforcesResultListResponse<RatingChange>();
      errorResponse.setStatus("500");
      return errorResponse;
    }
  }

  @RequestParams(
      required = {contestId},
      optional = {asManager, handles, from, count, includeSources})
  public CodeforcesResultListResponse<Submission> getSubmissionStatus(CodeforcesRequest request) {
    try {
      var uri = getSubmissionStatusURI(request);
      return invokeGetRequest(uri, Submission.class);
    } catch (URISyntaxException ex) {
      LOGGER.error(ex.getMessage());
      var errorResponse = new CodeforcesResultListResponse<Submission>();
      errorResponse.setStatus("500");
      return errorResponse;
    }
  }

  @RequestParams(
      required = {contestId},
      optional = {asManager, from, count, handles, room, showUnofficial, participantType})
  public CodeforcesResponse getContestStanding(CodeforcesRequest request) {
    try {
      var uri = getContestStandingsURI(request);
      return invokeGetRequest(uri, CodeforcesResultMapperCatalog.STANDINGS_API_RESULT_MAPPER);
    } catch (URISyntaxException ex) {
      LOGGER.error(ex.getMessage());
      var errorResponse = new CodeforcesResponse();
      errorResponse.setStatus("500");
      return errorResponse;
    }
  }
}
