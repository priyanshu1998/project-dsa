package dev.priyanshu.core.mapper;

import dev.priyanshu.core.adapter.model.CodeforcesResponse;
import dev.priyanshu.core.adapter.model.ResultType;
import dev.priyanshu.leetcode.entity.LeetcodeCodeforcesProblem;
import java.io.IOException;
import org.apache.hc.core5.http.HttpEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.JsonNodeType;
import tools.jackson.databind.node.ObjectNode;

public class CodeforcesResultMapper {
  private static final Logger LOGGER = LoggerFactory.getLogger(CodeforcesResultMapper.class);

  private static final ObjectMapper mapper = new ObjectMapper();

  private JsonNode enrichedResultNode(JsonNode node, String type) {
    return switch (node.getNodeType()) {
      case JsonNodeType.ARRAY -> mapper.createObjectNode().put("type", type).set("data", node);

      case JsonNodeType.POJO, JsonNodeType.OBJECT -> ((ObjectNode) node).put("type", type);
      default ->
          throw new IllegalStateException(String.format("Unknown type: %s", node.getNodeType()));
    };
  }

  private JsonNode enrichWithType(HttpEntity responseEntity, String type) throws IOException {
    var rootNode = mapper.readTree(responseEntity.getContent());
    var newResultNode = enrichedResultNode(rootNode.get(CodeforcesResponse.Fields.result), type);
    return ((ObjectNode) rootNode).set("result", newResultNode);
  }

  public CodeforcesResponse getProblemSet(HttpEntity entity) {
    try {
      var node = enrichWithType(entity, ResultType.PROBLEM_SET);
      return mapper.treeToValue(node, CodeforcesResponse.class);
    } catch (IOException ex) {
      LOGGER.trace("Failed to map response for type: {}", ResultType.PROBLEM_SET, ex);
      var errorResponse = new CodeforcesResponse();
      errorResponse.setStatus("500");
      errorResponse.setComment("Internal Server Error");
      return errorResponse;
    }
  }

  LeetcodeCodeforcesProblem toLeetcodeProblem(String problem) {
    return mapper.readValue(problem, LeetcodeCodeforcesProblem.class);
  }

  public CodeforcesResponse getContestList(HttpEntity entity) {
    try {
      var node = enrichWithType(entity, ResultType.CONTEST_LIST);
      return mapper.treeToValue(node, CodeforcesResponse.class);
    } catch (IOException ex) {
      LOGGER.trace("Failed to map response for type: {}", ResultType.CONTEST_LIST, ex);
      var errorResponse = new CodeforcesResponse();
      errorResponse.setStatus("500");
      errorResponse.setComment("Internal Server Error");
      return errorResponse;
    }
  }
}
