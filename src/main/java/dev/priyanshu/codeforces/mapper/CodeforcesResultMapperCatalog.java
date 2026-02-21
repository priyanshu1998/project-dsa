package dev.priyanshu.codeforces.mapper;

import dev.priyanshu.codeforces.adapter.model.CodeforcesResponse;
import dev.priyanshu.codeforces.adapter.model.result.ResultType;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ObjectNode;

public class CodeforcesResultMapperCatalog {
  private static final Logger LOGGER = LoggerFactory.getLogger(CodeforcesResultMapperCatalog.class);

  private static final ObjectMapper mapper = new ObjectMapper();

  private static void enrichWithType(JsonNode rootNode, String type) throws IOException {
    var resultNode = (ObjectNode) rootNode.get(CodeforcesResponse.Fields.result);
    resultNode.put("type", type);
  }

  private static CodeforcesResponseMapStrategy mappingStrategy(String type) {
    return (entity) -> {
      try {
        var rootNode = mapper.readTree(entity.getContent());
        enrichWithType(rootNode, type);
        return mapper.treeToValue(rootNode, CodeforcesResponse.class);
      } catch (IOException ex) {
        LOGGER.trace("Failed to map response for type: {}", ResultType.PROBLEMS_RESULT, ex);
        var errorResponse = new CodeforcesResponse();
        errorResponse.setStatus("500");
        errorResponse.setComment("");
        return errorResponse;
      }
    };
  }

  // ProblemSet Adapter
  public static CodeforcesResponseMapStrategy PROBLEMS_API_RESULT_MAPPER =
      mappingStrategy(ResultType.PROBLEMS_RESULT);

  // Contest Adapter
  public static CodeforcesResponseMapStrategy STANDINGS_API_RESULT_MAPPER =
      mappingStrategy(ResultType.STANDINGS_RESULT);
}
