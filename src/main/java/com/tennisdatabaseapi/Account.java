package com.tennisdatabaseapi;

import java.util.Map;

/** Your key. Reached as {@code tennis.account}. */
public final class Account {
    private final TennisDatabaseApi client;

    Account(TennisDatabaseApi client) { this.client = client; }

    /**
     * {@code GET /v1/usage}: your plan, calls used, limits and the dates it reads. Not counted as a call. On the free
     * key.
     */
    public Response usage() {
        return client.get("/v1/usage", TennisDatabaseApi.with(null));
    }
}
