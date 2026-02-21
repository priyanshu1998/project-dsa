package dev.priyanshu.codeforces.mapper;

import dev.priyanshu.codeforces.adapter.model.CodeforcesResultListResponse;
import org.apache.hc.core5.http.HttpEntity;

public interface CodeforcesResultListMapStrategy<T> {

  CodeforcesResultListResponse<T> map(HttpEntity item);
}
