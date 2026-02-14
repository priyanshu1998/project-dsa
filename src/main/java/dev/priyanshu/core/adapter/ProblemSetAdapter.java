package dev.priyanshu.core.adapter;

import dev.priyanshu.core.adapter.model.CodeforcesRequest;
import dev.priyanshu.core.adapter.model.CodeforcesResponse;
import dev.priyanshu.core.annotations.RequestParams;
import dev.priyanshu.core.mapper.CodeforcesResultMapper;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.URIScheme;
import org.apache.hc.core5.net.URIBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProblemSetAdapter {
  private static final String CODEFORCES = "codeforces.com"; // host
  private static final String PROBLEMS_API = "/api/problemset.problems";
  private static final String RECENT_STATUS_API = "/api/problemset.recentStatus";

  private static final Logger LOGGER = LoggerFactory.getLogger(ProblemSetAdapter.class);

  CodeforcesResultMapper mapper = new CodeforcesResultMapper();

  private static URI getProblemsURI(CodeforcesRequest request) throws URISyntaxException {
    LOGGER.trace("request: {}", request);
    var builder =
        new URIBuilder()
            .setScheme(URIScheme.HTTPS.getId())
            .setHost(CODEFORCES)
            .setPath(PROBLEMS_API);

    if (!request.getTags().isEmpty())
      builder.setParameter("tags", String.join(",", request.getTags()));

    if (!request.getProblemsetName().isEmpty())
      builder.setParameter("problemsetName", request.getProblemsetName());

    return builder.build();
  }

  @RequestParams(optional = {"tags", "problemsetName"})
  public CodeforcesResponse getProblems(CodeforcesRequest request) {

    try (var httpClient = HttpClients.createDefault()) {
      var uri = getProblemsURI(request);
      var httpGet = new HttpGet(uri);

      LOGGER.info("Invoking: {} ", httpGet);
      var response =
          httpClient.execute(httpGet, payload -> mapper.getProblemSet(payload.getEntity()));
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
