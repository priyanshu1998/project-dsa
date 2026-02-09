package dev.priyanshu.core.mapper;

import dev.priyanshu.codeforces.entity.Problem;
import dev.priyanshu.core.adapter.CodeforcesResponse;
import dev.priyanshu.core.adapter.CodeforcesResult;
import dev.priyanshu.core.adapter.ProblemSetResult;
import dev.priyanshu.core.entity.leetcode.LeetcodeCodeforcesProblem;
import org.apache.hc.core5.http.HttpEntity;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.util.Optional;

public class CodeforcesResultMapper {

    private static final ObjectMapper mapper = new ObjectMapper();

    private JsonNode enrichWithTye(HttpEntity responseEntity) throws IOException {
        var rootNode = mapper.readTree(responseEntity.getContent());
        ((ObjectNode) Optional.ofNullable(rootNode.get(CodeforcesResponse.Fields.result))
                .orElseThrow(()->new IllegalStateException("Unexpected Response")))
                .put("type", ProblemSetResult.PROBLEM_SET);

        return rootNode;
    }

    public CodeforcesResponse getResult(HttpEntity entity) {
        try {
            var node = enrichWithTye(entity);
            return mapper.treeToValue(node, CodeforcesResponse.class);
        } catch (IOException ex){
            var errorResponse = new CodeforcesResponse();
            errorResponse.setStatus("500");
            errorResponse.setComment("Internal Server Error");
            return errorResponse;
        }
    }

    LeetcodeCodeforcesProblem toLeetcodeProblem(String problem){
        return mapper.readValue(problem, LeetcodeCodeforcesProblem.class);
    }
}
