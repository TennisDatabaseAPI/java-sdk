package com.tennisdatabaseapi;

import java.util.Map;

/** The ranking lists, now and on any date, and Elo. Reached as {@code tennis.rankings}. */
public final class Rankings {
    private final TennisDatabaseApi client;

    Rankings(TennisDatabaseApi client) { this.client = client; }

    /**
     * {@code GET /v1/rankings}: the singles rankings now, with each player's highest ranking and Elo. On the free
     * key.
     *
     * @param options any of {@code tour}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response current(Map<String, ?> options) {
        return client.get("/v1/rankings", TennisDatabaseApi.with(options));
    }

    /**
     * {@code GET /v1/rankings}: the singles rankings now, with each player's highest ranking and Elo. On the free
     * key.
     */
    public Response current() { return current(Map.of()); }

    /**
     * {@code GET /v1/rankings}: the singles rankings now, with each player's highest ranking and Elo. On the free
     * key.
     *
     * @param options any of {@code limit}, {@code page}, {@code cursor}
     */
    public Response current(String tour, Map<String, ?> options) {
        return client.get("/v1/rankings", TennisDatabaseApi.with(options, "tour", tour));
    }

    /**
     * {@code GET /v1/rankings}: the singles rankings now, with each player's highest ranking and Elo. On the free
     * key.
     */
    public Response current(String tour) { return current(tour, Map.of()); }

    /**
     * {@code GET /v1/rankings/{date}}: the list of the week of a date, men from 1973 and women from 2003. {@code list} is {@code singles} or, for women, {@code doubles}.
     *
     * @param options any of {@code tour}, {@code list}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response onDate(String date, Map<String, ?> options) {
        return client.get("/v1/rankings/{date}", TennisDatabaseApi.with(options, "date", date));
    }

    /** {@code GET /v1/rankings/{date}}: the list of the week of a date, men from 1973 and women from 2003. {@code list} is {@code singles} or, for women, {@code doubles}. */
    public Response onDate(String date) { return onDate(date, Map.of()); }

    /**
     * {@code GET /v1/rankings/{date}}: the list of the week of a date, men from 1973 and women from 2003. {@code list} is {@code singles} or, for women, {@code doubles}.
     *
     * @param options any of {@code list}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response onDate(String date, String tour, Map<String, ?> options) {
        return client.get("/v1/rankings/{date}", TennisDatabaseApi.with(options, "date", date, "tour", tour));
    }

    /** {@code GET /v1/rankings/{date}}: the list of the week of a date, men from 1973 and women from 2003. {@code list} is {@code singles} or, for women, {@code doubles}. */
    public Response onDate(String date, String tour) { return onDate(date, tour, Map.of()); }

    /**
     * {@code GET /v1/elo}: the players Elo rates highest, overall or on one surface. {@code surface} is {@code all},
     * {@code hard}, {@code clay} or {@code grass}. On the free key.
     *
     * @param options any of {@code tour}, {@code surface}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response elo(Map<String, ?> options) {
        return client.get("/v1/elo", TennisDatabaseApi.with(options));
    }

    /**
     * {@code GET /v1/elo}: the players Elo rates highest, overall or on one surface. {@code surface} is {@code all},
     * {@code hard}, {@code clay} or {@code grass}. On the free key.
     */
    public Response elo() { return elo(Map.of()); }

    /**
     * {@code GET /v1/elo}: the players Elo rates highest, overall or on one surface. {@code surface} is {@code all},
     * {@code hard}, {@code clay} or {@code grass}. On the free key.
     *
     * @param options any of {@code surface}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response elo(String tour, Map<String, ?> options) {
        return client.get("/v1/elo", TennisDatabaseApi.with(options, "tour", tour));
    }

    /**
     * {@code GET /v1/elo}: the players Elo rates highest, overall or on one surface. {@code surface} is {@code all},
     * {@code hard}, {@code clay} or {@code grass}. On the free key.
     */
    public Response elo(String tour) { return elo(tour, Map.of()); }
}
