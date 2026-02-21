package dev.priyanshu.core.adapter;

import static dev.priyanshu.codeforces.adapter.model.CodeforcesRequest.Fields.count;
import static dev.priyanshu.codeforces.adapter.model.CodeforcesRequest.Fields.problemsetName;

import dev.priyanshu.codeforces.adapter.model.CodeforcesRequest;
import dev.priyanshu.codeforces.adapter.model.CodeforcesResponse;
import dev.priyanshu.codeforces.adapter.model.CodeforcesResultListResponse;
import dev.priyanshu.codeforces.entity.Submission;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Optional;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.URIScheme;
import org.apache.hc.core5.net.URIBuilder;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.logging.Logger;
import org.junit.platform.commons.logging.LoggerFactory;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class ExperimentTests {
  private static final String CODEFORCES = "codeforces.com"; // host
  private static final String RECENT_STATUS_API = "/api/problemset.recentStatus";
  private static final TypeReference<CodeforcesResultListResponse<Submission>> type =
      new TypeReference<>() {};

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

  private static final Logger LOGGER = LoggerFactory.getLogger(ExperimentTests.class);

  public CodeforcesResultListResponse<Submission> FIXEDgetRecentActions(CodeforcesRequest request) {
    try (var httpClient = HttpClients.createDefault()) {
      var uri = getRecentActionsURI(request);

      var httpGet = new HttpGet(uri);
      //            LOGGER.info("Invoking request {} ", httpGet);

      return httpClient.execute(
          httpGet,
          payload -> {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(payload.getEntity().getContent(), type);
          });

    } catch (IOException ex) {
      //            LOGGER.error(ex.getMessage());
      var errorResponse = new CodeforcesResponse();
      errorResponse.setStatus("500");
      errorResponse.setComment("Error during invoking GET request");
      return null;
    } catch (URISyntaxException e) {
      throw new RuntimeException(e);
    }
  }

  @Test
  void test() {
    var req = new CodeforcesRequest();
    req.setMaxCount(20);

    var res = this.FIXEDgetRecentActions(req);
    System.out.println(res);
  }
}
