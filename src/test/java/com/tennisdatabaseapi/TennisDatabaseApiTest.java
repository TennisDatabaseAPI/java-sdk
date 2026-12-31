package com.tennisdatabaseapi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import org.junit.jupiter.api.Test;

class TennisDatabaseApiTest {
    /** Answers what it is told to, and keeps what it was asked. No network and no key. */
    static final class Fake implements Transport {
        final Deque<Object> answers = new ArrayDeque<>();
        final List<String> asked = new ArrayList<>();
        final List<Map<String, String>> headers = new ArrayList<>();
        String body;

        Fake say(int status, String text, String... h) {
            Map<String, String> m = new java.util.HashMap<>();
            for (int i = 0; i < h.length; i += 2) m.put(h[i], h[i + 1]);
            answers.add(new Result(status, m, text.getBytes(StandardCharsets.UTF_8)));
            return this;
        }

        @Override public Result send(String method, String url, Map<String, String> h, byte[] b) throws IOException {
            asked.add(method + " " + url.replace(TennisDatabaseApi.BASE_URL, ""));
            headers.add(h);
            body = b == null ? null : new String(b, StandardCharsets.UTF_8);
            Object a = answers.isEmpty() ? new Result(200, null, "{\"data\":[],\"meta\":{}}".getBytes(StandardCharsets.UTF_8)) : answers.poll();
            if (a instanceof IOException) throw (IOException) a;
            return (Result) a;
        }
    }

    final Fake fake = new Fake();
    final TennisDatabaseApi client = TennisDatabaseApi.builder().key("test-key").longestWait(Duration.ofSeconds(2)).transport(fake).build();

    void asks(String wanted, Supplier<Response> call) {
        fake.asked.clear();
        call.get();
        assertEquals(wanted, fake.asked.get(0));
    }

    @Test void everyMethodAsksForItsOwnAddress() {
        asks("GET /v1/matches", () -> client.matches.onDay());
        asks("GET /v1/matches?date=7", () -> client.matches.onDay(Map.of("date", 7)));
        asks("GET /v1/matches?date=date%2Fx", () -> client.matches.onDay("date/x"));
        asks("GET /v1/matches?date=date%2Fx&tour=7", () -> client.matches.onDay("date/x", Map.of("tour", 7)));
        asks("GET /v1/results/yesterday", () -> client.matches.yesterday());
        asks("GET /v1/results/yesterday?tour=7", () -> client.matches.yesterday(Map.of("tour", 7)));
        asks("GET /v1/fixtures", () -> client.matches.fixtures());
        asks("GET /v1/fixtures?tour=7", () -> client.matches.fixtures(Map.of("tour", 7)));
        asks("GET /v1/live", () -> client.matches.live());
        asks("GET /v1/live?tour=7", () -> client.matches.live(Map.of("tour", 7)));
        asks("GET /v1/live/id%2Fx", () -> client.matches.liveMatch("id/x"));
        asks("GET /v1/live/id%2Fx/statistics", () -> client.matches.liveStatistics("id/x"));
        asks("GET /v1/live/id%2Fx/statistics?period=7", () -> client.matches.liveStatistics("id/x", Map.of("period", 7)));
        asks("GET /v1/live/changes", () -> client.matches.liveChanges());
        asks("GET /v1/live/changes?since=7", () -> client.matches.liveChanges(Map.of("since", 7)));
        asks("GET /v1/live/changes?since=since%2Fx", () -> client.matches.liveChanges("since/x"));
        asks("GET /v1/live/changes?since=since%2Fx&match=7", () -> client.matches.liveChanges("since/x", Map.of("match", 7)));
        asks("GET /v1/matches/id%2Fx", () -> client.matches.get("id/x"));
        asks("GET /v1/matches/id%2Fx/statistics", () -> client.matches.statistics("id/x"));
        asks("GET /v1/matches/id%2Fx/points", () -> client.matches.points("id/x"));
        asks("GET /v1/matches/id%2Fx/odds", () -> client.matches.prices("id/x"));
        asks("GET /v1/matches/id%2Fx/moves", () -> client.matches.priceMoves("id/x"));
        asks("GET /v1/players?search=search%2Fx", () -> client.players.search("search/x"));
        asks("GET /v1/players?search=search%2Fx&tour=7", () -> client.players.search("search/x", Map.of("tour", 7)));
        asks("GET /v1/players/id%2Fx", () -> client.players.get("id/x"));
        asks("GET /v1/players/id%2Fx/matches", () -> client.players.matches("id/x"));
        asks("GET /v1/players/id%2Fx/matches?season=7", () -> client.players.matches("id/x", Map.of("season", 7)));
        asks("GET /v1/players/id%2Fx/matches?season=2026", () -> client.players.matches("id/x", 2026));
        asks("GET /v1/players/id%2Fx/matches?season=2026&from=7", () -> client.players.matches("id/x", 2026, Map.of("from", 7)));
        asks("GET /v1/players/id%2Fx/seasons", () -> client.players.seasons("id/x"));
        asks("GET /v1/players/id%2Fx/statistics", () -> client.players.statistics("id/x"));
        asks("GET /v1/players/id%2Fx/statistics?season=7", () -> client.players.statistics("id/x", Map.of("season", 7)));
        asks("GET /v1/players/id%2Fx/statistics?season=2026", () -> client.players.statistics("id/x", 2026));
        asks("GET /v1/players/id%2Fx/statistics?season=2026&surface=7", () -> client.players.statistics("id/x", 2026, Map.of("surface", 7)));
        asks("GET /v1/players/id%2Fx/statistics/seasons", () -> client.players.seasonStatistics("id/x"));
        asks("GET /v1/players/id%2Fx/statistics/seasons?from_season=7", () -> client.players.seasonStatistics("id/x", Map.of("from_season", 7)));
        asks("GET /v1/players/id%2Fx/titles", () -> client.players.titles("id/x"));
        asks("GET /v1/players/id%2Fx/titles?tier=7", () -> client.players.titles("id/x", Map.of("tier", 7)));
        asks("GET /v1/players/id%2Fx/rankings", () -> client.players.rankings("id/x"));
        asks("GET /v1/players/id%2Fx/rankings?from=7", () -> client.players.rankings("id/x", Map.of("from", 7)));
        asks("GET /v1/players/id%2Fx/elo", () -> client.players.elo("id/x"));
        asks("GET /v1/players/id%2Fx/elo?limit=7", () -> client.players.elo("id/x", Map.of("limit", 7)));
        asks("GET /v1/h2h/a%2Fx/b%2Fx", () -> client.players.headToHead("a/x", "b/x"));
        asks("GET /v1/h2h/a%2Fx/b%2Fx?limit=7", () -> client.players.headToHead("a/x", "b/x", Map.of("limit", 7)));
        asks("GET /v1/h2h/a%2Fx/b%2Fx/statistics", () -> client.players.headToHeadStatistics("a/x", "b/x"));
        asks("GET /v1/h2h/a%2Fx/b%2Fx/statistics?surface=7", () -> client.players.headToHeadStatistics("a/x", "b/x", Map.of("surface", 7)));
        asks("GET /v1/rankings", () -> client.rankings.current());
        asks("GET /v1/rankings?tour=7", () -> client.rankings.current(Map.of("tour", 7)));
        asks("GET /v1/rankings?tour=tour%2Fx", () -> client.rankings.current("tour/x"));
        asks("GET /v1/rankings?tour=tour%2Fx&limit=7", () -> client.rankings.current("tour/x", Map.of("limit", 7)));
        asks("GET /v1/rankings/date%2Fx", () -> client.rankings.onDate("date/x"));
        asks("GET /v1/rankings/date%2Fx?tour=7", () -> client.rankings.onDate("date/x", Map.of("tour", 7)));
        asks("GET /v1/rankings/date%2Fx?tour=tour%2Fx", () -> client.rankings.onDate("date/x", "tour/x"));
        asks("GET /v1/rankings/date%2Fx?tour=tour%2Fx&list=7", () -> client.rankings.onDate("date/x", "tour/x", Map.of("list", 7)));
        asks("GET /v1/elo", () -> client.rankings.elo());
        asks("GET /v1/elo?tour=7", () -> client.rankings.elo(Map.of("tour", 7)));
        asks("GET /v1/elo?tour=tour%2Fx", () -> client.rankings.elo("tour/x"));
        asks("GET /v1/elo?tour=tour%2Fx&surface=7", () -> client.rankings.elo("tour/x", Map.of("surface", 7)));
        asks("GET /v1/tournaments", () -> client.tournaments.search());
        asks("GET /v1/tournaments?search=7", () -> client.tournaments.search(Map.of("search", 7)));
        asks("GET /v1/tournaments?search=search%2Fx", () -> client.tournaments.search("search/x"));
        asks("GET /v1/tournaments?search=search%2Fx&tour=7", () -> client.tournaments.search("search/x", Map.of("tour", 7)));
        asks("GET /v1/tournaments/id%2Fx", () -> client.tournaments.get("id/x"));
        asks("GET /v1/tournaments/id%2Fx/champions", () -> client.tournaments.champions("id/x"));
        asks("GET /v1/tournaments/id%2Fx/2026", () -> client.tournaments.season("id/x", 2026));
        asks("GET /v1/tournaments/id%2Fx/2026?has_points=7", () -> client.tournaments.season("id/x", 2026, Map.of("has_points", 7)));
        asks("GET /v1/tournaments/id%2Fx/2026/draw", () -> client.tournaments.draw("id/x", 2026));
        asks("GET /v1/calendar", () -> client.tournaments.calendar());
        asks("GET /v1/calendar?date=7", () -> client.tournaments.calendar(Map.of("date", 7)));
        asks("GET /v1/calendar?date=date%2Fx", () -> client.tournaments.calendar("date/x"));
        asks("GET /v1/calendar?date=date%2Fx&tour=7", () -> client.tournaments.calendar("date/x", Map.of("tour", 7)));
        asks("GET /v1/doubles", () -> client.doubles.onDay());
        asks("GET /v1/doubles?date=7", () -> client.doubles.onDay(Map.of("date", 7)));
        asks("GET /v1/doubles?date=date%2Fx", () -> client.doubles.onDay("date/x"));
        asks("GET /v1/doubles?date=date%2Fx&tour=7", () -> client.doubles.onDay("date/x", Map.of("tour", 7)));
        asks("GET /v1/doubles/matches/id%2Fx/statistics", () -> client.doubles.statistics("id/x"));
        asks("GET /v1/doubles/matches/id%2Fx/points", () -> client.doubles.points("id/x"));
        asks("GET /v1/doubles/pairs/id%2Fx", () -> client.doubles.pair("id/x"));
        asks("GET /v1/doubles/pairs/id%2Fx?limit=7", () -> client.doubles.pair("id/x", Map.of("limit", 7)));
        asks("GET /v1/markets/accuracy", () -> client.markets.accuracy());
        asks("GET /v1/markets/upsets", () -> client.markets.upsets());
        asks("GET /v1/markets/margins", () -> client.markets.margins());
        asks("GET /v1/records", () -> client.records.allTime());
        asks("GET /v1/records?tour=tour%2Fx", () -> client.records.allTime("tour/x"));
        asks("GET /v1/records/2026", () -> client.records.season(2026));
        asks("GET /v1/records/2026?tour=tour%2Fx", () -> client.records.season(2026, "tour/x"));
        asks("GET /v1/search?q=q%2Fx", () -> client.database.search("q/x"));
        asks("GET /v1/meta/coverage", () -> client.database.coverage());
        asks("GET /v1/meta/coverage?season=7", () -> client.database.coverage(Map.of("season", 7)));
        asks("GET /v1/freshness", () -> client.database.freshness());
        asks("GET /v1/changes", () -> client.database.changes());
        asks("GET /v1/changes?since=7", () -> client.database.changes(Map.of("since", 7)));
        asks("GET /v1/changes?since=since%2Fx", () -> client.database.changes("since/x"));
        asks("GET /v1/changes?since=since%2Fx&dataset=7", () -> client.database.changes("since/x", Map.of("dataset", 7)));
        asks("GET /v1/usage", () -> client.account.usage());
    }

    @Test void theKeyGoesInAHeader() {
        client.get("/v1/anything");
        assertEquals("Bearer " + "test-key", fake.headers.get(0).get("Authorization"));
        assertFalse(fake.asked.get(0).contains("test-key"));
        assertFalse(client.toString().contains("test-key"));
    }

    @Test void theKeyIsNeededAndNeverSentInTheOpen() {
        assertThrows(IllegalArgumentException.class, () -> new TennisDatabaseApi("  "));
        assertThrows(IllegalArgumentException.class, () -> TennisDatabaseApi.builder().key("k").baseUrl("http://example.com").build());
        assertThrows(IllegalArgumentException.class, () -> TennisDatabaseApi.builder().key("k").baseUrl("http://localhost.example.com").build());
    }

    @Test void aMissingIdIsSaidBeforeAnythingIsSent() {
        assertThrows(IllegalArgumentException.class, () -> client.get("/v1/x/{id}"));
        assertThrows(IllegalArgumentException.class, () -> client.get("/v1/x/{id}", Map.of("id", " ")));
        assertTrue(fake.asked.isEmpty());
    }

    @Test void fieldsAreReadByName() {
        fake.say(200, "{\"data\":{\"name\":\"Zo\\u00eb \\\"Z\\\"\",\"age\":31,\"avg\":98.5,\"live\":true,\"gone\":null,\"in\":{\"list\":[{\"a\":1},{\"a\":2}]}},\"meta\":{\"request_id\":\"r1\"}}", "x-ratelimit-remaining", "59");
        Response r = client.get("/v1/x");
        Row d = r.data();
        assertEquals("Zoë \"Z\"", d.text("name"));
        assertEquals(Long.valueOf(31), d.whole("age"));
        assertEquals(Double.valueOf(98.5), d.decimal("avg"));
        assertEquals(Long.valueOf(2), d.whole("in.list.1.a"));
        assertEquals(Long.valueOf(2), Long.valueOf(d.rows("in.list").size()));
        assertTrue(d.flag("live") && !d.has("gone") && d.has("age"));
        assertTrue(d.text("nowhere.at.all") == null && d.whole("name") == null && d.decimal("gone") == null && d.text("in.list.9.a") == null);
        assertTrue(d.row("nowhere").isEmpty() && d.rows("name").isEmpty() && r.rows().isEmpty());
        assertEquals("r1", r.requestId());
        assertEquals(Long.valueOf(59), r.rateLimit().remaining());
        assertTrue(r.rateLimit().quotaRemaining() == null);
        assertEquals(d.toString(), Row.of(Json.parse(d.toString())).toString());
    }

    @Test void listsPageThemselves() {
        fake.say(200, "{\"data\":[{\"n\":1},{\"n\":2}],\"meta\":{\"next_cursor\":\"c/2\"}}").say(200, "{\"data\":[{\"n\":3}],\"meta\":{\"next_cursor\":null}}");
        StringBuilder got = new StringBuilder();
        for (Row r : client.get("/v1/x", Map.of("limit", 2, "page", 1)).items()) got.append(r.whole("n"));
        assertEquals("123", got.toString());
        assertEquals("GET /v1/x?limit=2&cursor=c%2F2", fake.asked.get(1));
    }

    @Test void noPageIsFetchedBeyondWhatIsWanted() {
        fake.say(200, "{\"data\":[{\"n\":1},{\"n\":2}],\"meta\":{\"next_cursor\":\"c\"}}");
        int n = 0;
        for (Row r : client.get("/v1/x").items(2)) n++;
        assertEquals(2, n);
        assertEquals(1, fake.asked.size());
    }

    @Test void aCursorThatStandsStillEndsTheWalk() {
        for (int i = 0; i < 5; i++) fake.say(200, "{\"data\":[],\"meta\":{\"next_cursor\":\"same\"}}");
        int pages = 0;
        for (Response r : client.get("/v1/x").pages()) pages++;
        assertEquals(1, pages);
        assertEquals(2, fake.asked.size());
    }

    @Test void anAnswerCanSayThatItIsTheLast() {
        fake.say(200, "{\"data\":[{\"n\":1}],\"meta\":{\"next_cursor\":\"keep\",\"has_more\":false}}");
        Response r = client.get("/v1/x");
        assertTrue(!r.hasMore() && r.nextPage() == null);
        assertEquals("keep", r.nextCursor());
    }

    @Test void everyProblemHasItsOwnKind() {
        fake.say(401, "{\"error\":{\"code\":\"unknown_key\",\"message\":\"No.\"}}").say(402, "{\"error\":{\"code\":\"upgrade_required\",\"message\":\"Bigger plan.\",\"plan_needed\":\"pro\",\"request_id\":\"r9\"}}")
            .say(404, "{}").say(400, "<html>").say(302, "").say(200, "not json");
        assertThrows(TennisException.Authentication.class, () -> client.get("/v1/x"));
        TennisException.UpgradeRequired e = assertThrows(TennisException.UpgradeRequired.class, () -> client.get("/v1/x"));
        assertEquals("pro r9 Bigger plan. (request r9)", e.planNeeded() + " " + e.requestId() + " " + e.getMessage());
        assertEquals("http_404", assertThrows(TennisException.NotFound.class, () -> client.get("/v1/x")).code());
        assertThrows(TennisException.Validation.class, () -> client.get("/v1/x"));
        assertEquals(302, assertThrows(TennisException.class, () -> client.get("/v1/x")).status());
        assertEquals("bad_answer", assertThrows(TennisException.class, () -> client.get("/v1/x")).code());
        assertEquals(6, fake.asked.size());
    }

    @Test void whatIsTriedAgain() {
        fake.say(429, "{\"error\":{\"code\":\"rate_limited\",\"message\":\"Wait.\"}}", "retry-after", "0").say(503, "{}", "retry-after", "0").say(200, "{\"data\":{\"ok\":true}}");
        assertTrue(client.get("/v1/x").data().flag("ok"));
        fake.answers.add(new IOException("gone"));
        assertTrue(client.get("/v1/x").rows().isEmpty());
        assertEquals(5, fake.asked.size());
    }

    @Test void whatIsNotTriedAgain() {
        fake.say(429, "{\"error\":{\"code\":\"quota_exceeded\",\"message\":\"Used up.\"}}", "retry-after", "0").say(429, "{\"error\":{\"code\":\"rate_limited\",\"message\":\"Wait.\"}}", "retry-after", "41").say(500, "{}", "retry-after", "0");
        assertThrows(TennisException.QuotaExceeded.class, () -> client.get("/v1/x"));
        assertEquals(Long.valueOf(41), assertThrows(TennisException.RateLimited.class, () -> client.get("/v1/x")).retryAfter());
        assertThrows(TennisException.Server.class, () -> client.request("POST", "/v1/x", Map.of(), Map.of("a", Arrays.asList("b", null)), "cursor"));
        assertEquals(3, fake.asked.size());
        assertEquals("{\"a\":[\"b\",null]}", fake.body);
    }

    @Test void aTextCutShortIsAnErrorOfOurs() {
        for (String s : new String[] {"", "{", "[1,", "\"a", "\"a\\", "\"\\u00", "{\"a\"", "nul", "1 2"}) assertThrows(IllegalArgumentException.class, () -> Json.parse(s));
        assertEquals("[1,-2.5,\"\\t\",{}]", Json.write(Json.parse(" [ 1 , -2.5 , \"\\t\" , { } ] ")));
    }
}
