package com.tennisdatabaseapi;

import java.util.Map;

/** Tournaments, their seasons, draws and champions, and the week's calendar. Reached as {@code tennis.tournaments}. */
public final class Tournaments {
    private final TennisDatabaseApi client;

    Tournaments(TennisDatabaseApi client) { this.client = client; }

    /**
     * {@code GET /v1/tournaments}: tournaments by name, tour or tier. On the free key.
     *
     * @param options any of {@code search}, {@code tour}, {@code tier}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response search(Map<String, ?> options) {
        return client.get("/v1/tournaments", TennisDatabaseApi.with(options));
    }

    /** {@code GET /v1/tournaments}: tournaments by name, tour or tier. On the free key. */
    public Response search() { return search(Map.of()); }

    /**
     * {@code GET /v1/tournaments}: tournaments by name, tour or tier. On the free key.
     *
     * @param options any of {@code tour}, {@code tier}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response search(String search, Map<String, ?> options) {
        return client.get("/v1/tournaments", TennisDatabaseApi.with(options, "search", search));
    }

    /** {@code GET /v1/tournaments}: tournaments by name, tour or tier. On the free key. */
    public Response search(String search) { return search(search, Map.of()); }

    /** {@code GET /v1/tournaments/{id}}: a tournament and every season held. On the free key. */
    public Response get(String id) {
        return client.get("/v1/tournaments/{id}", TennisDatabaseApi.with(null, "id", id));
    }

    /**
     * {@code GET /v1/tournaments/{id}/champions}: the final of every season, and who has won it most. On the free
     * key.
     */
    public Response champions(String id) {
        return client.get("/v1/tournaments/{id}/champions", TennisDatabaseApi.with(null, "id", id));
    }

    /**
     * {@code GET /v1/tournaments/{id}/{season}}: every match of one season.
     *
     * @param options any of {@code has_points}, {@code has_statistics}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response season(String id, int season, Map<String, ?> options) {
        return client.get("/v1/tournaments/{id}/{season}", TennisDatabaseApi.with(options, "id", id, "season", season));
    }

    /** {@code GET /v1/tournaments/{id}/{season}}: every match of one season. */
    public Response season(String id, int season) { return season(id, season, Map.of()); }

    /** {@code GET /v1/tournaments/{id}/{season}/draw}: one season round by round, with seeds and entry. */
    public Response draw(String id, int season) {
        return client.get("/v1/tournaments/{id}/{season}/draw", TennisDatabaseApi.with(null, "id", id, "season", season));
    }

    /**
     * {@code GET /v1/calendar}: the events played in the week of a date, this week when left out. {@code season}, or
     * {@code from} and {@code to}, read further. On the free key.
     *
     * @param options any of {@code date}, {@code tour}, {@code tier}, {@code season}, {@code from}, {@code to},
     * {@code surface}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response calendar(Map<String, ?> options) {
        return client.get("/v1/calendar", TennisDatabaseApi.with(options));
    }

    /**
     * {@code GET /v1/calendar}: the events played in the week of a date, this week when left out. {@code season}, or
     * {@code from} and {@code to}, read further. On the free key.
     */
    public Response calendar() { return calendar(Map.of()); }

    /**
     * {@code GET /v1/calendar}: the events played in the week of a date, this week when left out. {@code season}, or
     * {@code from} and {@code to}, read further. On the free key.
     *
     * @param options any of {@code tour}, {@code tier}, {@code season}, {@code from}, {@code to}, {@code surface},
     * {@code limit}, {@code page}, {@code cursor}
     */
    public Response calendar(String date, Map<String, ?> options) {
        return client.get("/v1/calendar", TennisDatabaseApi.with(options, "date", date));
    }

    /**
     * {@code GET /v1/calendar}: the events played in the week of a date, this week when left out. {@code season}, or
     * {@code from} and {@code to}, read further. On the free key.
     */
    public Response calendar(String date) { return calendar(date, Map.of()); }
}
