package dev.priyanshu.core.adapter;

import dev.priyanshu.core.adapter.model.CodeforcesResponse;
import dev.priyanshu.core.mapper.CodeforcesResponseMapper;
import java.io.IOException;
import java.net.URI;
import java.util.function.BiFunction;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class CodeforcesRESTAdapter {
  private static final Logger LOGGER = LoggerFactory.getLogger(CodeforcesRESTAdapter.class);

  private static final BiFunction<URI, CodeforcesResponseMapper, CodeforcesResponse> GET =
      (uri, mapper) -> {
        try (var httpClient = HttpClients.createDefault()) {
          var httpGet = new HttpGet(uri);
          LOGGER.info("Invoking request {} ", httpGet);
          var response = httpClient.execute(httpGet, payload -> mapper.map(payload.getEntity()));
          LOGGER.info("Response code: {}", response.getStatus());
          LOGGER.debug("request uri: {} response: {}", uri, response);
          return response;

        } catch (IOException ex) {
          LOGGER.error(ex.getMessage());
          var errorResponse = new CodeforcesResponse();
          errorResponse.setStatus("500");
          errorResponse.setComment("Error during invoking GET request");
          return errorResponse;
        }
      };

  protected CodeforcesResponse invokeGetRequest(URI uri, CodeforcesResponseMapper mapper) {
    return GET.apply(uri, mapper);
  }
}
