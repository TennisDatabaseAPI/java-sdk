package com.tennisdatabaseapi;

import java.util.Map;

/** What is held, how current it is, and one search over it all. Reached as {@code tennis.database}. */
public final class Database {
    private final TennisDatabaseApi client;

    Database(TennisDatabaseApi client) { this.client = client; }

    /** {@code GET /v1/search}: players and tournaments together, by at least 2 letters of a name. On the free key. */
    public Response search(String q) {
        return client.get("/v1/search", TennisDatabaseApi.with(null, "q", q));
    }

    /**
     * {@code GET /v1/meta/coverage}: what is held, season by season. On the free key.
     *
     * @param options any of {@code season}, {@code tour}, {@code tier}
     */
    public Response coverage(Map<String, ?> options) {
        return client.get("/v1/meta/coverage", TennisDatabaseApi.with(options));
    }

    /** {@code GET /v1/meta/coverage}: what is held, season by season. On the free key. */
    public Response coverage() { return coverage(Map.of()); }

    /** {@code GET /v1/freshness}: the newest day held of each kind of data. Not counted as a call. On the free key. */
    public Response freshness() {
        return client.get("/v1/freshness", TennisDatabaseApi.with(null));
    }

    /**
     * {@code GET /v1/changes}: which matches were added, corrected or removed since a time in UTC, the last 24 hours
     * when left out. {@code dataset} is {@code matches}, {@code points}, {@code statistics} or {@code odds}.
     *
     * @param options any of {@code since}, {@code dataset}, {@code tour}, {@code per_page}, {@code cursor}
     */
    public Response changes(Map<String, ?> options) {
        return client.get("/v1/changes", TennisDatabaseApi.with(options));
    }

    /**
     * {@code GET /v1/changes}: which matches were added, corrected or removed since a time in UTC, the last 24 hours
     * when left out. {@code dataset} is {@code matches}, {@code points}, {@code statistics} or {@code odds}.
     */
    public Response changes() { return changes(Map.of()); }

    /**
     * {@code GET /v1/changes}: which matches were added, corrected or removed since a time in UTC, the last 24 hours
     * when left out. {@code dataset} is {@code matches}, {@code points}, {@code statistics} or {@code odds}.
     *
     * @param options any of {@code dataset}, {@code tour}, {@code per_page}, {@code cursor}
     */
    public Response changes(String since, Map<String, ?> options) {
        return client.get("/v1/changes", TennisDatabaseApi.with(options, "since", since));
    }

    /**
     * {@code GET /v1/changes}: which matches were added, corrected or removed since a time in UTC, the last 24 hours
     * when left out. {@code dataset} is {@code matches}, {@code points}, {@code statistics} or {@code odds}.
     */
    public Response changes(String since) { return changes(since, Map.of()); }
}
