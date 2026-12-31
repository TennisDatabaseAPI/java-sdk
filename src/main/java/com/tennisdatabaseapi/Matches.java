package com.tennisdatabaseapi;

import java.util.Map;

/** Results, fixtures, live scores and everything held about one match. Reached as {@code tennis.matches}. */
public final class Matches {
    private final TennisDatabaseApi client;

    Matches(TennisDatabaseApi client) { this.client = client; }

    /**
     * {@code GET /v1/matches}: every singles match of a day, with scores and closing prices. {@code date} can also be
     * {@code today} or {@code yesterday}, and is today when left out. {@code from} and {@code to} read a range
     * instead, up to 366 days. On the free key.
     *
     * @param options any of {@code date}, {@code tour}, {@code tier}, {@code tournament}, {@code from}, {@code to},
     * {@code has_points}, {@code has_statistics}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response onDay(Map<String, ?> options) {
        return client.get("/v1/matches", TennisDatabaseApi.with(options));
    }

    /**
     * {@code GET /v1/matches}: every singles match of a day, with scores and closing prices. {@code date} can also be
     * {@code today} or {@code yesterday}, and is today when left out. {@code from} and {@code to} read a range
     * instead, up to 366 days. On the free key.
     */
    public Response onDay() { return onDay(Map.of()); }

    /**
     * {@code GET /v1/matches}: every singles match of a day, with scores and closing prices. {@code date} can also be
     * {@code today} or {@code yesterday}, and is today when left out. {@code from} and {@code to} read a range
     * instead, up to 366 days. On the free key.
     *
     * @param options any of {@code tour}, {@code tier}, {@code tournament}, {@code from}, {@code to}, {@code has_points}, {@code has_statistics}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response onDay(String date, Map<String, ?> options) {
        return client.get("/v1/matches", TennisDatabaseApi.with(options, "date", date));
    }

    /**
     * {@code GET /v1/matches}: every singles match of a day, with scores and closing prices. {@code date} can also be
     * {@code today} or {@code yesterday}, and is today when left out. {@code from} and {@code to} read a range
     * instead, up to 366 days. On the free key.
     */
    public Response onDay(String date) { return onDay(date, Map.of()); }

    /**
     * {@code GET /v1/results/yesterday}: yesterday's results. On the free key.
     *
     * @param options any of {@code tour}, {@code tier}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response yesterday(Map<String, ?> options) {
        return client.get("/v1/results/yesterday", TennisDatabaseApi.with(options));
    }

    /** {@code GET /v1/results/yesterday}: yesterday's results. On the free key. */
    public Response yesterday() { return yesterday(Map.of()); }

    /**
     * {@code GET /v1/fixtures}: matches under way and up to two days ahead, with start time, rankings and Elo. {@code include} is {@code bookmakers}, {@code markets} or both with a comma between. On the free key.
     *
     * @param options any of {@code tour}, {@code tier}, {@code tournament}, {@code player}, {@code include}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response fixtures(Map<String, ?> options) {
        return client.get("/v1/fixtures", TennisDatabaseApi.with(options));
    }

    /** {@code GET /v1/fixtures}: matches under way and up to two days ahead, with start time, rankings and Elo. {@code include} is {@code bookmakers}, {@code markets} or both with a comma between. On the free key. */
    public Response fixtures() { return fixtures(Map.of()); }

    /**
     * {@code GET /v1/live}: singles matches in play, read every 15 seconds, and those just finished. {@code status}
     * is {@code live} or {@code finished}.
     *
     * @param options any of {@code tour}, {@code tier}, {@code tournament}, {@code status}, {@code player}, {@code match_id}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response live(Map<String, ?> options) {
        return client.get("/v1/live", TennisDatabaseApi.with(options));
    }

    /**
     * {@code GET /v1/live}: singles matches in play, read every 15 seconds, and those just finished. {@code status}
     * is {@code live} or {@code finished}.
     */
    public Response live() { return live(Map.of()); }

    /** {@code GET /v1/live/{id}}: one match in play, point by point. {@code id} is the {@code lv_} id from {@code live()}. */
    public Response liveMatch(String id) {
        return client.get("/v1/live/{id}", TennisDatabaseApi.with(null, "id", id));
    }

    /**
     * {@code GET /v1/live/{id}/statistics}: running serve and return figures of a match in play. {@code period} is
     * {@code match}, {@code set_1} to {@code set_5} or {@code current_set}.
     *
     * @param options any of {@code period}
     */
    public Response liveStatistics(String id, Map<String, ?> options) {
        return client.get("/v1/live/{id}/statistics", TennisDatabaseApi.with(options, "id", id));
    }

    /**
     * {@code GET /v1/live/{id}/statistics}: running serve and return figures of a match in play. {@code period} is
     * {@code match}, {@code set_1} to {@code set_5} or {@code current_set}.
     */
    public Response liveStatistics(String id) { return liveStatistics(id, Map.of()); }

    /**
     * {@code GET /v1/live/changes}: only what is new in live matches: each point, game and set. Pass the last
     * answer's {@code nextCursor()} as {@code since} to get what came after it.
     *
     * @param options any of {@code since}, {@code match}, {@code player}, {@code tour}, {@code tier}, {@code per_page}
     */
    public Response liveChanges(Map<String, ?> options) {
        return client.get("/v1/live/changes", TennisDatabaseApi.with(options));
    }

    /**
     * {@code GET /v1/live/changes}: only what is new in live matches: each point, game and set. Pass the last
     * answer's {@code nextCursor()} as {@code since} to get what came after it.
     */
    public Response liveChanges() { return liveChanges(Map.of()); }

    /**
     * {@code GET /v1/live/changes}: only what is new in live matches: each point, game and set. Pass the last
     * answer's {@code nextCursor()} as {@code since} to get what came after it.
     *
     * @param options any of {@code match}, {@code player}, {@code tour}, {@code tier}, {@code per_page}
     */
    public Response liveChanges(String since, Map<String, ?> options) {
        return client.get("/v1/live/changes", TennisDatabaseApi.with(options, "since", since));
    }

    /**
     * {@code GET /v1/live/changes}: only what is new in live matches: each point, game and set. Pass the last
     * answer's {@code nextCursor()} as {@code since} to get what came after it.
     */
    public Response liveChanges(String since) { return liveChanges(since, Map.of()); }

    /**
     * {@code GET /v1/matches/{id}}: one match in full, with statistics, prices, court, weather and every point. On
     * the free key.
     */
    public Response get(String id) {
        return client.get("/v1/matches/{id}", TennisDatabaseApi.with(null, "id", id));
    }

    /** {@code GET /v1/matches/{id}/statistics}: serve and return figures for the match and each set. On the free key. */
    public Response statistics(String id) {
        return client.get("/v1/matches/{id}/statistics", TennisDatabaseApi.with(null, "id", id));
    }

    /** {@code GET /v1/matches/{id}/points}: every game and point, with who served and who broke. On the free key. */
    public Response points(String id) {
        return client.get("/v1/matches/{id}/points", TennisDatabaseApi.with(null, "id", id));
    }

    /**
     * {@code GET /v1/matches/{id}/odds}: closing and opening prices, and the games, sets and score markets. On the
     * free key.
     */
    public Response prices(String id) {
        return client.get("/v1/matches/{id}/odds", TennisDatabaseApi.with(null, "id", id));
    }

    /** {@code GET /v1/matches/{id}/moves}: each change of the match price before the start, timed. On the free key. */
    public Response priceMoves(String id) {
        return client.get("/v1/matches/{id}/moves", TennisDatabaseApi.with(null, "id", id));
    }
}
