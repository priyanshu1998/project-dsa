package dev.priyanshu.core.mapper;

import dev.priyanshu.core.adapter.model.CodeforcesResultListResponse;
import org.apache.hc.core5.http.HttpEntity;

public interface CodeforcesResultListMapStrategy<T> {

  CodeforcesResultListResponse<T> map(HttpEntity item);
}
