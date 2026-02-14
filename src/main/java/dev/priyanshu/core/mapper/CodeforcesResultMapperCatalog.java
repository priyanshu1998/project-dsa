package dev.priyanshu.core.mapper;

import dev.priyanshu.core.adapter.model.CodeforcesResponse;
import dev.priyanshu.core.adapter.model.ResultType;
import java.io.IOException;
import org.apache.hc.core5.http.HttpEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.JsonNodeType;
import tools.jackson.databind.node.ObjectNode;

public class CodeforcesResultMapperCatalog {
  private static final Logger LOGGER = LoggerFactory.getLogger(CodeforcesResultMapperCatalog.class);

  private static final ObjectMapper mapper = new ObjectMapper();

  private static JsonNode enrichedResultNode(JsonNode node, String type) {
    return switch (node.getNodeType()) {
      case JsonNodeType.ARRAY -> mapper.createObjectNode().put("type", type).set("data", node);

      case JsonNodeType.POJO, JsonNodeType.OBJECT -> ((ObjectNode) node).put("type", type);
      default ->
          throw new IllegalStateException(String.format("Unknown type: %s", node.getNodeType()));
    };
  }

  private static JsonNode enrichWithType(HttpEntity responseEntity, String type)
      throws IOException {
    var rootNode = mapper.readTree(responseEntity.getContent());
    var newResultNode = enrichedResultNode(rootNode.get(CodeforcesResponse.Fields.result), type);
    return ((ObjectNode) rootNode).set("result", newResultNode);
  }

  private static CodeforcesResponseMapper mappingStrategy(String type) {
    return (entity) -> {
      try {
        var node = enrichWithType(entity, type);
        return mapper.treeToValue(node, CodeforcesResponse.class);
      } catch (IOException ex) {
        LOGGER.trace("Failed to map response for type: {}", ResultType.PROBLEM_SET, ex);
        var errorResponse = new CodeforcesResponse();
        errorResponse.setStatus("500");
        errorResponse.setComment("");
        return errorResponse;
      }
    };
  }

  // ProblemSet Adapter
  public static CodeforcesResponseMapper PROBLEMSET_API_MAPPER =
      CodeforcesResultMapperCatalog.mappingStrategy(ResultType.PROBLEM_SET);
  public static CodeforcesResponseMapper RECENT_STATUS_API_MAPPER =
      CodeforcesResultMapperCatalog.mappingStrategy(ResultType.RECENT_ACTION_LIST);

  // Contest Adapter
  public static CodeforcesResponseMapper CONTEST_LIST_API_MAPPER =
      CodeforcesResultMapperCatalog.mappingStrategy(ResultType.CONTEST_LIST);

  public static CodeforcesResponseMapper HACK_LIST_API_MAPPER =
      CodeforcesResultMapperCatalog.mappingStrategy(ResultType.HACK_LIST);

  public static CodeforcesResponseMapper RATING_CHANGES_API_MAPPER =
      CodeforcesResultMapperCatalog.mappingStrategy(ResultType.RATING_CHANGE_LIST);
}
