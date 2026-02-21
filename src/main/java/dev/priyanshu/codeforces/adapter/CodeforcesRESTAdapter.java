package dev.priyanshu.codeforces.adapter;

import dev.priyanshu.codeforces.adapter.model.CodeforcesResponse;
import dev.priyanshu.codeforces.adapter.model.CodeforcesResultListResponse;
import dev.priyanshu.codeforces.adapter.model.result.ResultType;
import dev.priyanshu.codeforces.mapper.CodeforcesResponseMapStrategy;
import dev.priyanshu.codeforces.mapper.CodeforcesResultListMapStrategy;
import java.io.IOException;
import java.net.URI;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.ObjectMapper;

public abstract class CodeforcesRESTAdapter {
  private static final Logger LOGGER = LoggerFactory.getLogger(CodeforcesRESTAdapter.class);

  public CodeforcesResponse invokeGetRequest(URI uri, CodeforcesResponseMapStrategy mapper) {
    try (var httpClient = HttpClients.createDefault()) {
      var httpGet = new HttpGet(uri);
      LOGGER.info("request for result object {} ", httpGet);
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
  }

  public <T> CodeforcesResultListResponse<T> invokeGetRequest(
      URI uri, CodeforcesResultListMapStrategy<T> mapper, Class<T> clazz) {

    try (var httpClient = HttpClients.createDefault()) {
      var httpGet = new HttpGet(uri);
      LOGGER.info("{}, result list {} ", clazz, httpGet);
      var response = httpClient.execute(httpGet, payload -> mapper.map(payload.getEntity()));
      LOGGER.info("{}, response code: {}", clazz, response.getStatus());
      LOGGER.debug("{}, List result, request uri: {} response: {}", clazz, uri, response);
      return response;
    } catch (IOException ex) {
      LOGGER.error(ex.getMessage());
      var errorResponse = new CodeforcesResultListResponse<T>();
      errorResponse.setStatus("500");
      errorResponse.setComment("Error during invoking GET request");
      return errorResponse;
    }
  }

  private static <T> CodeforcesResultListMapStrategy<T> mappingStrategy(JavaType javaType) {
    return (entity) -> {
      try {
        return new ObjectMapper().readValue(entity.getContent(), javaType);
      } catch (IOException ex) {
        LOGGER.trace("Failed to map response for type: {}", ResultType.PROBLEMS_RESULT, ex);
        var errorResponse = new CodeforcesResultListResponse<T>();
        errorResponse.setStatus("500");
        errorResponse.setComment("");
        return errorResponse;
      }
    };
  }

  public <T> CodeforcesResultListResponse<T> invokeGetRequest(URI uri, Class<T> clazz) {
    JavaType javaType =
        new ObjectMapper()
            .getTypeFactory()
            .constructParametricType(CodeforcesResultListResponse.class, clazz);
    return invokeGetRequest(uri, mappingStrategy(javaType), clazz);
  }
}
