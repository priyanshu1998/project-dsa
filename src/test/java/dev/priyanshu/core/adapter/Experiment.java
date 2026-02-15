package dev.priyanshu.core.adapter;

import static dev.priyanshu.core.adapter.model.CodeforcesRequest.Fields.count;
import static dev.priyanshu.core.adapter.model.CodeforcesRequest.Fields.problemsetName;

import dev.priyanshu.codeforces.entity.RecentAction;
import dev.priyanshu.core.adapter.model.CodeforcesRequest;
import dev.priyanshu.core.adapter.model.CodeforcesResponse;
import dev.priyanshu.core.adapter.model.CodeforcesResultListResponse;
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

public class Experiment {
  private static final String CODEFORCES = "codeforces.com"; // host
  private static final String RECENT_STATUS_API = "/api/problemset.recentStatus";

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

  private static final Logger LOGGER = LoggerFactory.getLogger(Experiment.class);

  public CodeforcesResultListResponse<RecentAction> BROKENgetRecentActions(
      CodeforcesRequest request) {
    try (var httpClient = HttpClients.createDefault()) {
      var uri = getRecentActionsURI(request);

      var httpGet = new HttpGet(uri);
      //            LOGGER.info("Invoking request {} ", httpGet);

      var type = new TypeReference<CodeforcesResultListResponse<RecentAction>>() {};
      CodeforcesResultListResponse<RecentAction> response =
          httpClient.execute(
              httpGet,
              payload -> {
                ObjectMapper mapper = new ObjectMapper();
                return mapper.readValue(payload.getEntity().getContent(), type);
              });
      //            LOGGER.info("Response code: {}", response.getStatus());
      //            LOGGER.debug("request uri: {} response: {}", uri, response);
      return response;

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

    var res = this.BROKENgetRecentActions(req);
    System.out.println(req);
  }
}
