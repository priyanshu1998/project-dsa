package dev.priyanshu.codeforces.mapper;

import dev.priyanshu.codeforces.adapter.model.CodeforcesResponse;
import org.apache.hc.core5.http.HttpEntity;

public interface CodeforcesResponseMapStrategy {

  CodeforcesResponse map(HttpEntity item);
}
