package dev.priyanshu.core.adapter;

import dev.priyanshu.codeforces.entity.Problem;
import dev.priyanshu.core.mapper.CodeforcesResultMapper;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.URIScheme;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.net.URIBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;

public class ProblemSetAdapter {
    public static final String CODEFORCES = "codeforces.com"; // host
    public static final String PROBLEMS_API = "/api/problemset.problems";
    public static final String RECENT_STATUS_API = "/api/problemset.recentStatus";

    private static final Logger LOGGER = LoggerFactory.getLogger(ProblemSetAdapter.class);

    CodeforcesResultMapper mapper = new CodeforcesResultMapper();
    ObjectMapper objectMapper = new ObjectMapper();

    public CodeforcesResponse getProblems(CodeforcesRequest request) {

        try (var httpClient = HttpClients.createDefault()){
            var uri = getProblemURI(request);
            var httpGet = new HttpGet(uri);
            LOGGER.info("Invoking {}", httpGet);
            var response = httpClient.execute(httpGet, payload -> {
                if (LOGGER.isTraceEnabled()) {
                    String responseBody = EntityUtils.toString(payload.getEntity(), StandardCharsets.UTF_8);
                    LOGGER.trace("Response body: {}", responseBody);
                }

                return mapper.getResult(payload.getEntity());
            });
            LOGGER.debug("Request: {} code: {}", request, response.status);
            return response;
        } catch (URISyntaxException|IOException ex){
            LOGGER.error(ex.getMessage());
            var errorResponse = new CodeforcesResponse();
            errorResponse.setStatus("500");
            return errorResponse;
        }
    }

    private static URI getProblemURI(CodeforcesRequest request) throws URISyntaxException {
        var builder =  new URIBuilder()
                .setScheme(URIScheme.HTTPS.getId())
                .setHost(CODEFORCES)
                .setPath(PROBLEMS_API);

        if(!request.getTags().isEmpty())

                builder.setParameter("tags", String.join(",", request.getTags()));

        if(!request.getProblemsetName().isEmpty())
            builder.setParameter("problemsetName", request.getProblemsetName());

        return builder.build();
    }
}
