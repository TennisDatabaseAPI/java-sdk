package com.tennisdatabaseapi;

import java.util.Map;

/** What closing prices have said about results, counted over the whole archive. Reached as {@code tennis.markets}. */
public final class Markets {
    private final TennisDatabaseApi client;

    Markets(TennisDatabaseApi client) { this.client = client; }

    /**
     * {@code GET /v1/markets/accuracy}: how often the closing favourite won, by price, level, surface and season. On
     * the free key.
     */
    public Response accuracy() {
        return client.get("/v1/markets/accuracy", TennisDatabaseApi.with(null));
    }

    /**
     * {@code GET /v1/markets/upsets}: the biggest upsets at Grand Slam and tour level, by closing price. On the free
     * key.
     */
    public Response upsets() {
        return client.get("/v1/markets/upsets", TennisDatabaseApi.with(null));
    }

    /** {@code GET /v1/markets/margins}: each bookmaker's average margin since the start of last year. */
    public Response margins() {
        return client.get("/v1/markets/margins", TennisDatabaseApi.with(null));
    }
}
