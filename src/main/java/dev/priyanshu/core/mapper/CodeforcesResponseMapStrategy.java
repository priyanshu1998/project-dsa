package dev.priyanshu.core.mapper;

import dev.priyanshu.core.adapter.model.CodeforcesResponse;
import org.apache.hc.core5.http.HttpEntity;

public interface CodeforcesResponseMapStrategy {

  CodeforcesResponse map(HttpEntity item);
}
