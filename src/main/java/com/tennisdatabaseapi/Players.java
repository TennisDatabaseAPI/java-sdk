package com.tennisdatabaseapi;

import java.util.Map;

/** Players: search, profiles, results, statistics, titles, rankings and head to head. Reached as {@code tennis.players}. */
public final class Players {
    private final TennisDatabaseApi client;

    Players(TennisDatabaseApi client) { this.client = client; }

    /**
     * {@code GET /v1/players}: find players by at least 3 letters of a name. On the free key.
     *
     * @param options any of {@code tour}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response search(String search, Map<String, ?> options) {
        return client.get("/v1/players", TennisDatabaseApi.with(options, "search", search));
    }

    /** {@code GET /v1/players}: find players by at least 3 letters of a name. On the free key. */
    public Response search(String search) { return search(search, Map.of()); }

    /** {@code GET /v1/players/{id}}: a player's profile, with wins and losses by surface. On the free key. */
    public Response get(String id) {
        return client.get("/v1/players/{id}", TennisDatabaseApi.with(null, "id", id));
    }

    /**
     * {@code GET /v1/players/{id}/matches}: a player's matches, newest first. {@code result} is {@code won} or {@code lost}, and {@code opponent_rank_max=10} keeps to opponents ranked in the top ten that day.
     *
     * @param options any of {@code season}, {@code from}, {@code to}, {@code surface}, {@code tier}, {@code round},
     * {@code opponent}, {@code opponent_rank_max}, {@code result}, {@code status}, {@code has_points}, {@code has_statistics}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response matches(String id, Map<String, ?> options) {
        return client.get("/v1/players/{id}/matches", TennisDatabaseApi.with(options, "id", id));
    }

    /** {@code GET /v1/players/{id}/matches}: a player's matches, newest first. {@code result} is {@code won} or {@code lost}, and {@code opponent_rank_max=10} keeps to opponents ranked in the top ten that day. */
    public Response matches(String id) { return matches(id, Map.of()); }

    /**
     * {@code GET /v1/players/{id}/matches}: a player's matches, newest first. {@code result} is {@code won} or {@code lost}, and {@code opponent_rank_max=10} keeps to opponents ranked in the top ten that day.
     *
     * @param options any of {@code from}, {@code to}, {@code surface}, {@code tier}, {@code round}, {@code opponent},
     * {@code opponent_rank_max}, {@code result}, {@code status}, {@code has_points}, {@code has_statistics}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response matches(String id, int season, Map<String, ?> options) {
        return client.get("/v1/players/{id}/matches", TennisDatabaseApi.with(options, "id", id, "season", season));
    }

    /** {@code GET /v1/players/{id}/matches}: a player's matches, newest first. {@code result} is {@code won} or {@code lost}, and {@code opponent_rank_max=10} keeps to opponents ranked in the top ten that day. */
    public Response matches(String id, int season) { return matches(id, season, Map.of()); }

    /** {@code GET /v1/players/{id}/seasons}: won and lost by season, and by surface within each. On the free key. */
    public Response seasons(String id) {
        return client.get("/v1/players/{id}/seasons", TennisDatabaseApi.with(null, "id", id));
    }

    /**
     * {@code GET /v1/players/{id}/statistics}: serve and return figures over many matches, beside those of the
     * opponents. {@code surface} is {@code hard}, {@code clay}, {@code grass} or {@code carpet}. {@code last_n} keeps
     * to the latest matches, and {@code before_match} to those completed before one started.
     *
     * @param options any of {@code season}, {@code surface}, {@code from}, {@code to}, {@code tier}, {@code round},
     * {@code opponent}, {@code opponent_rank_max}, {@code result}, {@code status}, {@code before_match}, {@code last_n}
     */
    public Response statistics(String id, Map<String, ?> options) {
        return client.get("/v1/players/{id}/statistics", TennisDatabaseApi.with(options, "id", id));
    }

    /**
     * {@code GET /v1/players/{id}/statistics}: serve and return figures over many matches, beside those of the
     * opponents. {@code surface} is {@code hard}, {@code clay}, {@code grass} or {@code carpet}. {@code last_n} keeps
     * to the latest matches, and {@code before_match} to those completed before one started.
     */
    public Response statistics(String id) { return statistics(id, Map.of()); }

    /**
     * {@code GET /v1/players/{id}/statistics}: serve and return figures over many matches, beside those of the
     * opponents. {@code surface} is {@code hard}, {@code clay}, {@code grass} or {@code carpet}. {@code last_n} keeps
     * to the latest matches, and {@code before_match} to those completed before one started.
     *
     * @param options any of {@code surface}, {@code from}, {@code to}, {@code tier}, {@code round}, {@code opponent},
     * {@code opponent_rank_max}, {@code result}, {@code status}, {@code before_match}, {@code last_n}
     */
    public Response statistics(String id, int season, Map<String, ?> options) {
        return client.get("/v1/players/{id}/statistics", TennisDatabaseApi.with(options, "id", id, "season", season));
    }

    /**
     * {@code GET /v1/players/{id}/statistics}: serve and return figures over many matches, beside those of the
     * opponents. {@code surface} is {@code hard}, {@code clay}, {@code grass} or {@code carpet}. {@code last_n} keeps
     * to the latest matches, and {@code before_match} to those completed before one started.
     */
    public Response statistics(String id, int season) { return statistics(id, season, Map.of()); }

    /**
     * {@code GET /v1/players/{id}/statistics/seasons}: serve and return figures season by season, beside those of the
     * opponents.
     *
     * @param options any of {@code from_season}, {@code to_season}, {@code surface}
     */
    public Response seasonStatistics(String id, Map<String, ?> options) {
        return client.get("/v1/players/{id}/statistics/seasons", TennisDatabaseApi.with(options, "id", id));
    }

    /**
     * {@code GET /v1/players/{id}/statistics/seasons}: serve and return figures season by season, beside those of the
     * opponents.
     */
    public Response seasonStatistics(String id) { return seasonStatistics(id, Map.of()); }

    /**
     * {@code GET /v1/players/{id}/titles}: every final won and lost, by level. On the free key.
     *
     * @param options any of {@code tier}
     */
    public Response titles(String id, Map<String, ?> options) {
        return client.get("/v1/players/{id}/titles", TennisDatabaseApi.with(options, "id", id));
    }

    /** {@code GET /v1/players/{id}/titles}: every final won and lost, by level. On the free key. */
    public Response titles(String id) { return titles(id, Map.of()); }

    /**
     * {@code GET /v1/players/{id}/rankings}: ranking and points week by week, newest first. {@code items()} walks the
     * weeks.
     *
     * @param options any of {@code from}, {@code to}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response rankings(String id, Map<String, ?> options) {
        return client.get("/v1/players/{id}/rankings", TennisDatabaseApi.with(options, "id", id));
    }

    /**
     * {@code GET /v1/players/{id}/rankings}: ranking and points week by week, newest first. {@code items()} walks the
     * weeks.
     */
    public Response rankings(String id) { return rankings(id, Map.of()); }

    /**
     * {@code GET /v1/players/{id}/elo}: the Elo rating now, and before every match. {@code items()} walks the
     * matches.
     *
     * @param options any of {@code limit}, {@code page}, {@code cursor}
     */
    public Response elo(String id, Map<String, ?> options) {
        return client.get("/v1/players/{id}/elo", TennisDatabaseApi.with(options, "id", id));
    }

    /**
     * {@code GET /v1/players/{id}/elo}: the Elo rating now, and before every match. {@code items()} walks the
     * matches.
     */
    public Response elo(String id) { return elo(id, Map.of()); }

    /**
     * {@code GET /v1/h2h/{a}/{b}}: every meeting of two players. {@code meta().row("wins")} has the count for each.
     *
     * @param options any of {@code limit}, {@code page}, {@code cursor}
     */
    public Response headToHead(String a, String b, Map<String, ?> options) {
        return client.get("/v1/h2h/{a}/{b}", TennisDatabaseApi.with(options, "a", a, "b", b));
    }

    /** {@code GET /v1/h2h/{a}/{b}}: every meeting of two players. {@code meta().row("wins")} has the count for each. */
    public Response headToHead(String a, String b) { return headToHead(a, b, Map.of()); }

    /**
     * {@code GET /v1/h2h/{a}/{b}/statistics}: two players' serve and return figures added up over their matches
     * against each other.
     *
     * @param options any of {@code surface}, {@code season}, {@code tier}
     */
    public Response headToHeadStatistics(String a, String b, Map<String, ?> options) {
        return client.get("/v1/h2h/{a}/{b}/statistics", TennisDatabaseApi.with(options, "a", a, "b", b));
    }

    /**
     * {@code GET /v1/h2h/{a}/{b}/statistics}: two players' serve and return figures added up over their matches
     * against each other.
     */
    public Response headToHeadStatistics(String a, String b) { return headToHeadStatistics(a, b, Map.of()); }
}
