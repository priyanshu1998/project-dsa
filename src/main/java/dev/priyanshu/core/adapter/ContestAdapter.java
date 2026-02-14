package dev.priyanshu.core.adapter;

import dev.priyanshu.core.adapter.model.CodeforcesRequest;
import dev.priyanshu.core.adapter.model.CodeforcesResponse;
import dev.priyanshu.core.annotations.RequestParams;
import dev.priyanshu.core.mapper.CodeforcesResultMapper;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import lombok.Data;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.URIScheme;
import org.apache.hc.core5.net.URIBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Data
public class ContestAdapter {
  private static final String CODEFORCES = "codeforces.com"; // host
  private static final String HACKS_API = "/api/contest.hacks";
  private static final String LIST_API = "/api/contest.list";
  private static final String RATING_CHANGES_API = "/api/contest.ratingChanges";
  private static final String STANDINGS_API = "/api/contest.standings";
  private static final String STATUS_API = "/api/contest.status";

  CodeforcesResultMapper mapper = new CodeforcesResultMapper();
  private static final Logger LOGGER = LoggerFactory.getLogger(ContestAdapter.class);

  @RequestParams(optional = {"gym", "groupCode"})
  private static URI getContestsURI(CodeforcesRequest request) throws URISyntaxException {
    LOGGER.trace("request: {}", request);

    var builder =
        new URIBuilder().setScheme(URIScheme.HTTPS.getId()).setHost(CODEFORCES).setPath(LIST_API);

    if (request.getGym() != null) {
      builder.setParameter("gym", request.getGym().toString());
    }

    if (request.getGroupCode() != null) {
      builder.setParameter("groupCode", request.getGroupCode());
    }

    return builder.build();
  }

  public CodeforcesResponse getContests(CodeforcesRequest request) {
    try (var httpClient = HttpClients.createDefault()) {
      var uri = getContestsURI(request);
      var httpGet = new HttpGet(uri);

      LOGGER.info("Invoking: {}", httpGet);
      var response =
          httpClient.execute(httpGet, payload -> mapper.getContestList(payload.getEntity()));
      LOGGER.info("Response code: {}", response.getStatus());
      LOGGER.debug("request: {} response: {}", request, response);
      return response;
    } catch (URISyntaxException | IOException ex) {
      LOGGER.error(ex.getMessage());
      var errorResponse = new CodeforcesResponse();
      errorResponse.setStatus("500");
      return errorResponse;
    }
  }
}
