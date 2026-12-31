package com.tennisdatabaseapi;

import java.util.Map;

/** Doubles matches and pairs. Reached as {@code tennis.doubles}. */
public final class Doubles {
    private final TennisDatabaseApi client;

    Doubles(TennisDatabaseApi client) { this.client = client; }

    /**
     * {@code GET /v1/doubles}: every doubles match of a day, yesterday when left out, with both pairs and the score.
     *
     * @param options any of {@code date}, {@code tour}, {@code tier}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response onDay(Map<String, ?> options) {
        return client.get("/v1/doubles", TennisDatabaseApi.with(options));
    }

    /** {@code GET /v1/doubles}: every doubles match of a day, yesterday when left out, with both pairs and the score. */
    public Response onDay() { return onDay(Map.of()); }

    /**
     * {@code GET /v1/doubles}: every doubles match of a day, yesterday when left out, with both pairs and the score.
     *
     * @param options any of {@code tour}, {@code tier}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response onDay(String date, Map<String, ?> options) {
        return client.get("/v1/doubles", TennisDatabaseApi.with(options, "date", date));
    }

    /** {@code GET /v1/doubles}: every doubles match of a day, yesterday when left out, with both pairs and the score. */
    public Response onDay(String date) { return onDay(date, Map.of()); }

    /**
     * {@code GET /v1/doubles/matches/{id}/statistics}: each pair's serve and return figures, where the match has
     * them.
     */
    public Response statistics(String id) {
        return client.get("/v1/doubles/matches/{id}/statistics", TennisDatabaseApi.with(null, "id", id));
    }

    /** {@code GET /v1/doubles/matches/{id}/points}: every game and point, where the match has them. */
    public Response points(String id) {
        return client.get("/v1/doubles/matches/{id}/points", TennisDatabaseApi.with(null, "id", id));
    }

    /**
     * {@code GET /v1/doubles/pairs/{id}}: a pair's record together. {@code items()} walks their matches, newest
     * first.
     *
     * @param options any of {@code limit}, {@code page}, {@code cursor}
     */
    public Response pair(String id, Map<String, ?> options) {
        return client.get("/v1/doubles/pairs/{id}", TennisDatabaseApi.with(options, "id", id));
    }

    /**
     * {@code GET /v1/doubles/pairs/{id}}: a pair's record together. {@code items()} walks their matches, newest
     * first.
     */
    public Response pair(String id) { return pair(id, Map.of()); }
}
