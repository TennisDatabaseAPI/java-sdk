package com.tennisdatabaseapi;

import java.util.Map;

/** Who has won most. Reached as {@code tennis.records}. */
public final class Records {
    private final TennisDatabaseApi client;

    Records(TennisDatabaseApi client) { this.client = client; }

    /** {@code GET /v1/records}: the most matches won and the most titles, all time. On the free key. */
    public Response allTime() {
        return client.get("/v1/records", TennisDatabaseApi.with(null));
    }

    /** {@code GET /v1/records}: the most matches won and the most titles, all time. On the free key. */
    public Response allTime(String tour) {
        return client.get("/v1/records", TennisDatabaseApi.with(null, "tour", tour));
    }

    /** {@code GET /v1/records/{season}}: the most matches won and the most titles in one season. On the free key. */
    public Response season(int season) {
        return client.get("/v1/records/{season}", TennisDatabaseApi.with(null, "season", season));
    }

    /** {@code GET /v1/records/{season}}: the most matches won and the most titles in one season. On the free key. */
    public Response season(int season, String tour) {
        return client.get("/v1/records/{season}", TennisDatabaseApi.with(null, "season", season, "tour", tour));
    }
}
