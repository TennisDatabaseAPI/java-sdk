# Tennis Database API: Java client

The official Java client for the [Tennis Database API](https://tennisdatabaseapi.com): tennis results back to 1877 for men and women, live scores, fixtures, rankings, Elo, serve and return statistics, point by point, draws, head to head and closing prices.

[Website](https://tennisdatabaseapi.com) · [Documentation](https://tennisdatabaseapi.com/documentation) · [Get a free key](https://tennisdatabaseapi.com/documentation/quick-start) · [Plans](https://tennisdatabaseapi.com/pricing) · [Support](https://tennisdatabaseapi.com/support)

```java
TennisDatabaseApi tennis = new TennisDatabaseApi("your key");

for (Row match : tennis.matches.yesterday().items()) {
    System.out.println(match.text("winner.name") + " beat " + match.text("loser.name") + " " + match.text("score") + " at " + match.text("tournament.name"));
}
```

That runs on the free key.

## Contents

- [What the data covers](#what-the-data-covers)
- [Install](#install)
- [Quick start](#quick-start)
- [What the free key opens](#what-the-free-key-opens)
- [Recipes](#recipes): [find a player](#find-a-player) · [head to head](#head-to-head) · [serve and return statistics](#serve-and-return-statistics) · [rankings and Elo](#rankings-and-elo) · [a Grand Slam draw](#a-grand-slam-draw) · [fixtures and live scores](#fixtures-and-live-scores) · [point by point](#point-by-point)
- [Every method](#every-method)
- [Paging](#paging)
- [Errors](#errors)
- [Limits and retries](#limits-and-retries)
- [Settings](#settings)
- [Questions](#questions)

## What the data covers

| | |
|---|---|
| **Results** | More than 2.3 million matches from 1877 to today, from Grand Slams and tour events to challengers and ITF tournaments, singles and doubles |
| **Statistics** | Aces, double faults, first serve, break points, points won on serve and return and more, for the match and each set |
| **Point by point** | Every game in order, with who served, breaks, break points and set points |
| **Players** | Profiles, records by season and surface, titles, and head to head |
| **Rankings** | The lists now and by week, men from 1973 and women from 2003, and an Elo rating before every match |
| **Tournaments** | Every season held, with its matches, draw and champions |
| **Closing prices** | The market's closing and opening prices for matches already played, and how often the favourite won |
| **Now** | Fixtures up to two days ahead, and live scores read every 15 seconds |

Older and lower-level matches have fewer details than recent tour matches. The [coverage page](https://tennisdatabaseapi.com/coverage) counts what is held, season by season.

## Install

Java 11 or newer. Nothing else is installed: it uses Java's own HTTP client.

With Maven, through [JitPack](https://jitpack.io/#TennisDatabaseAPI/java-sdk):

```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependency>
    <groupId>com.github.TennisDatabaseAPI</groupId>
    <artifactId>java-sdk</artifactId>
    <version>v1.0.0</version>
</dependency>
```

With Gradle:

```groovy
repositories { maven { url 'https://jitpack.io' } }
dependencies { implementation 'com.github.TennisDatabaseAPI:java-sdk:v1.0.0' }
```

## Quick start

1. Get a [free key](https://tennisdatabaseapi.com/documentation/quick-start). No card is needed.
2. Set it as `TENNIS_API_KEY`, or pass it to `new TennisDatabaseApi("your key")`.
3. Ask for something:

```java
import com.tennisdatabaseapi.Row;
import com.tennisdatabaseapi.TennisDatabaseApi;
import java.util.Map;

public class WomensRanking {
    public static void main(String[] args) {
        TennisDatabaseApi tennis = new TennisDatabaseApi();
        for (Row r : tennis.rankings.current("women", Map.of("limit", 10)).rows()) {
            System.out.printf("%3d  %s, Elo %s%n", r.whole("rank"), r.text("player.name"), r.text("elo"));
        }
    }
}
```

An answer holds the data, and also tells you about the call. A dot in a name goes inside, and a number picks from a list: `text("champions.0.season")`. A field that is missing comes back as null, and never stops the program:

```java
Response answer = tennis.players.get("pl_f560sfd7");
Row player = answer.data();
player.text("full_name");                  // "Zverev Alexander"
player.toMap();                            // every field, as a Map
answer.meta();                             // paging, and what your plan left out
answer.rateLimit().quotaRemaining();       // calls left
```

There are more ready-to-run programs in [`examples/`](examples).

## What the free key opens

26 of the 46 endpoints here, marked **Free** in [the table below](#every-method), at 10 calls a minute and 50 a day. Matches on it run from yesterday to two days ahead. Rankings, Elo, player profiles, titles and champions are open too.

A call your plan does not reach throws `TennisException.UpgradeRequired`, and `planNeeded()` names the plan that opens it. A single field your plan does not include is still there, as `null`, and `held_back` in `meta()` says so.

## Recipes

### Find a player

```java
for (Row p : tennis.players.search("zverev", Map.of("tour", "men")).rows()) {
    System.out.println(p.text("id") + " " + p.text("full_name") + " " + p.text("country"));
}
```

Every list and match gives the same `id`, so you only look it up once.

### Head to head

```java
Response meetings = tennis.players.headToHead("pl_f560sfd7", "pl_3vde2gfg");
System.out.println(meetings.meta().row("wins"));        // the wins of each, by id
for (Row m : meetings.items()) {
    System.out.println(m.text("date") + " " + m.text("tournament.name") + " " + m.text("winner.name") + " " + m.text("score"));
}
```

### Serve and return statistics

```java
// One match, or one set of it
Row stats = tennis.matches.statistics("mt_9e5aq213").data().row("stats");
System.out.println(stats.text("match.aces.winner") + " aces to " + stats.text("match.aces.loser"));
System.out.println(stats.row("set_1").get("break_points_won"));

// A player's season on one surface, beside the opponents
Row clay = tennis.players.statistics("pl_f560sfd7", 2026, Map.of("surface", "clay")).data().row("stats");
System.out.println("Held serve in " + clay.text("service_games_won.player.pct") + "%, opponents in " + clay.text("service_games_won.opponents.pct") + "%");

// Season by season
for (Row s : tennis.players.seasonStatistics("pl_f560sfd7", Map.of("from_season", 2024)).data().rows("seasons")) {
    System.out.println(s.text("season") + ": " + s.whole("matches_played") + " matches, " + s.text("stats.aces.player.per_match") + " aces a match");
}
```

### Rankings and Elo

```java
for (Row r : tennis.rankings.current("men", Map.of("limit", 10)).rows()) {
    System.out.println(r.whole("rank") + " " + r.text("player.name") + " " + r.text("elo"));
}

Response then = tennis.rankings.onDate("2015-06-01", "men");                       // the list of that week
Response clay = tennis.rankings.elo("women", Map.of("surface", "clay"));          // the best on clay
System.out.println(then.rows().get(0).text("player.name") + " led in 2015, " + clay.rows().get(0).text("player.name") + " leads on clay");

for (Row w : tennis.players.rankings("pl_f560sfd7", Map.of("from", "2026-01-01")).items()) {
    System.out.println(w.text("week") + " " + w.whole("rank") + " " + w.text("points"));
}
```

### A Grand Slam draw

```java
Row draw = tennis.tournaments.draw("tn_1d50xrzv", 2026).data();                    // the men's US Open
for (Row r : draw.rows("rounds")) {
    System.out.println(r.text("round") + ": " + r.rows("matches").size() + " matches");
}

for (Row f : tennis.tournaments.champions("tn_1d50xrzv").data().rows("champions")) {
    System.out.println(f.text("season") + " " + f.text("champion.name") + " " + f.text("score"));
}
```

`tennis.tournaments.search("wimbledon")` finds the ids. The men's and women's events have one each.

### Fixtures and live scores

```java
for (Row f : tennis.matches.fixtures(Map.of("tier", "tour")).items()) {
    System.out.println(f.text("start_time") + " " + f.text("player_1.player.name") + " v " + f.text("player_2.player.name"));
}

for (Row m : tennis.matches.live().rows()) {
    System.out.println(m.text("id") + " " + m.text("score") + ", " + m.text("age_seconds") + " seconds old");
}

Response news = tennis.matches.liveChanges(Map.of("tour", "men"));                 // the last 15 minutes
if (news.nextCursor() != null) {
    Response later = tennis.matches.liveChanges(news.nextCursor(), Map.of("tour", "men"));      // and only what came after
    System.out.println(news.rows().size() + " changes, then " + later.rows().size() + " more");
}
```

### Point by point

```java
for (Row g : tennis.matches.points("mt_9e5aq213").data().rows("games")) {
    System.out.println("Set " + g.whole("set") + ", game " + g.whole("game") + (g.flag("break") ? ", a break" : "") + " " + g.get("points"));
}
```

## Every method

What a call must have goes first. Everything else is optional, and goes last as a map with the API's own names: `tennis.matches.yesterday(Map.of("tour", "women"))`. Days are written `2026-10-31`.

Each endpoint links to its own page in the documentation, with every parameter. **Paid** is any paid plan, **Live** a plan with live scores.

### Matches, results and live scores

| Call | Endpoint | What it gives | Plan |
|---|---|---|---|
| `matches.onDay()` | [`GET /v1/matches`](https://tennisdatabaseapi.com/documentation/endpoints/matches) | Every singles match of a day, with scores and closing prices | Free |
| `matches.yesterday()` | [`GET /v1/results/yesterday`](https://tennisdatabaseapi.com/documentation/endpoints/results-yesterday) | Yesterday's results | Free |
| `matches.fixtures()` | [`GET /v1/fixtures`](https://tennisdatabaseapi.com/documentation/endpoints/fixtures) | Matches under way and up to two days ahead, with start time, rankings and Elo | Free |
| `matches.live()` | [`GET /v1/live`](https://tennisdatabaseapi.com/documentation/endpoints/live) | Singles matches in play, read every 15 seconds, and those just finished | Live |
| `matches.liveMatch(id)` | [`GET /v1/live/{id}`](https://tennisdatabaseapi.com/documentation/endpoints/live-match) | One match in play, point by point | Live |
| `matches.liveStatistics(id)` | [`GET /v1/live/{id}/statistics`](https://tennisdatabaseapi.com/documentation/endpoints/live-statistics) | Running serve and return figures of a match in play | Live |
| `matches.liveChanges()` | [`GET /v1/live/changes`](https://tennisdatabaseapi.com/documentation/endpoints/live-changes) | Only what is new in live matches since the last call: each point, game and set | Live |
| `matches.get(id)` | [`GET /v1/matches/{id}`](https://tennisdatabaseapi.com/documentation/endpoints/match) | One match in full, with statistics, prices, court, weather and every point | Free |
| `matches.statistics(id)` | [`GET /v1/matches/{id}/statistics`](https://tennisdatabaseapi.com/documentation/endpoints/match-statistics) | Serve and return figures for the match and each set | Free |
| `matches.points(id)` | [`GET /v1/matches/{id}/points`](https://tennisdatabaseapi.com/documentation/endpoints/match-points) | Every game and point, with who served and who broke | Free |
| `matches.prices(id)` | [`GET /v1/matches/{id}/odds`](https://tennisdatabaseapi.com/documentation/endpoints/match-odds) | Closing and opening prices, and the games, sets and score markets | Free |
| `matches.priceMoves(id)` | [`GET /v1/matches/{id}/moves`](https://tennisdatabaseapi.com/documentation/endpoints/match-moves) | Each change of the match price before the start, timed | Free |

### Players

| Call | Endpoint | What it gives | Plan |
|---|---|---|---|
| `players.search(search)` | [`GET /v1/players`](https://tennisdatabaseapi.com/documentation/endpoints/players) | Find players by at least 3 letters of a name | Free |
| `players.get(id)` | [`GET /v1/players/{id}`](https://tennisdatabaseapi.com/documentation/endpoints/player) | A player's profile, with wins and losses by surface | Free |
| `players.matches(id)` | [`GET /v1/players/{id}/matches`](https://tennisdatabaseapi.com/documentation/endpoints/player-matches) | A player's matches, newest first | Paid |
| `players.seasons(id)` | [`GET /v1/players/{id}/seasons`](https://tennisdatabaseapi.com/documentation/endpoints/player-seasons) | Won and lost by season, and by surface within each | Free |
| `players.statistics(id)` | [`GET /v1/players/{id}/statistics`](https://tennisdatabaseapi.com/documentation/endpoints/player-statistics) | Serve and return figures over many matches, beside those of the opponents | Paid |
| `players.seasonStatistics(id)` | [`GET /v1/players/{id}/statistics/seasons`](https://tennisdatabaseapi.com/documentation/endpoints/player-statistics-seasons) | Serve and return figures season by season, beside those of the opponents | Paid |
| `players.titles(id)` | [`GET /v1/players/{id}/titles`](https://tennisdatabaseapi.com/documentation/endpoints/player-titles) | Every final won and lost, by level | Free |
| `players.rankings(id)` | [`GET /v1/players/{id}/rankings`](https://tennisdatabaseapi.com/documentation/endpoints/player-rankings) | Ranking and points week by week, newest first | Paid |
| `players.elo(id)` | [`GET /v1/players/{id}/elo`](https://tennisdatabaseapi.com/documentation/endpoints/player-elo) | The Elo rating now, and before every match | Paid |
| `players.headToHead(a, b)` | [`GET /v1/h2h/{a}/{b}`](https://tennisdatabaseapi.com/documentation/endpoints/h2h) | Every meeting of two players | Paid |
| `players.headToHeadStatistics(a, b)` | [`GET /v1/h2h/{a}/{b}/statistics`](https://tennisdatabaseapi.com/documentation/endpoints/h2h-statistics) | Two players' serve and return figures over their matches against each other | Paid |

### Rankings and Elo

| Call | Endpoint | What it gives | Plan |
|---|---|---|---|
| `rankings.current()` | [`GET /v1/rankings`](https://tennisdatabaseapi.com/documentation/endpoints/rankings) | The singles rankings now, with each player's highest ranking and Elo | Free |
| `rankings.onDate(date)` | [`GET /v1/rankings/{date}`](https://tennisdatabaseapi.com/documentation/endpoints/rankings-date) | The list of the week of a date, men from 1973 and women from 2003 | Paid |
| `rankings.elo()` | [`GET /v1/elo`](https://tennisdatabaseapi.com/documentation/endpoints/elo) | The players Elo rates highest, overall or on one surface | Free |

### Tournaments

| Call | Endpoint | What it gives | Plan |
|---|---|---|---|
| `tournaments.search()` | [`GET /v1/tournaments`](https://tennisdatabaseapi.com/documentation/endpoints/tournaments) | Tournaments by name, tour or tier | Free |
| `tournaments.get(id)` | [`GET /v1/tournaments/{id}`](https://tennisdatabaseapi.com/documentation/endpoints/tournament) | A tournament and every season held | Free |
| `tournaments.champions(id)` | [`GET /v1/tournaments/{id}/champions`](https://tennisdatabaseapi.com/documentation/endpoints/tournament-champions) | The final of every season, and who has won it most | Free |
| `tournaments.season(id, season)` | [`GET /v1/tournaments/{id}/{season}`](https://tennisdatabaseapi.com/documentation/endpoints/tournament-season) | Every match of one season | Paid |
| `tournaments.draw(id, season)` | [`GET /v1/tournaments/{id}/{season}/draw`](https://tennisdatabaseapi.com/documentation/endpoints/tournament-draw) | One season round by round, with seeds and entry | Paid |
| `tournaments.calendar()` | [`GET /v1/calendar`](https://tennisdatabaseapi.com/documentation/endpoints/calendar) | The events played in the week of a date, this week when left out | Free |

### Doubles

| Call | Endpoint | What it gives | Plan |
|---|---|---|---|
| `doubles.onDay()` | [`GET /v1/doubles`](https://tennisdatabaseapi.com/documentation/endpoints/doubles) | Every doubles match of a day, yesterday when left out, with both pairs and the score | Paid |
| `doubles.statistics(id)` | [`GET /v1/doubles/matches/{id}/statistics`](https://tennisdatabaseapi.com/documentation/endpoints/doubles-statistics) | Each pair's serve and return figures, where the match has them | Paid |
| `doubles.points(id)` | [`GET /v1/doubles/matches/{id}/points`](https://tennisdatabaseapi.com/documentation/endpoints/doubles-points) | Every game and point, where the match has them | Paid |
| `doubles.pair(id)` | [`GET /v1/doubles/pairs/{id}`](https://tennisdatabaseapi.com/documentation/endpoints/doubles-pair) | A pair's record together | Paid |

### Closing prices

| Call | Endpoint | What it gives | Plan |
|---|---|---|---|
| `markets.accuracy()` | [`GET /v1/markets/accuracy`](https://tennisdatabaseapi.com/documentation/endpoints/markets-accuracy) | How often the closing favourite won, by price, level, surface and season | Free |
| `markets.upsets()` | [`GET /v1/markets/upsets`](https://tennisdatabaseapi.com/documentation/endpoints/markets-upsets) | The biggest upsets at Grand Slam and tour level, by closing price | Free |
| `markets.margins()` | [`GET /v1/markets/margins`](https://tennisdatabaseapi.com/documentation/endpoints/markets-margins) | Each bookmaker's average margin since the start of last year | Paid |

### Records

| Call | Endpoint | What it gives | Plan |
|---|---|---|---|
| `records.allTime()` | [`GET /v1/records`](https://tennisdatabaseapi.com/documentation/endpoints/records) | The most matches won and the most titles, all time | Free |
| `records.season(season)` | [`GET /v1/records/{season}`](https://tennisdatabaseapi.com/documentation/endpoints/records-season) | The most matches won and the most titles in one season | Free |

### Search and coverage

| Call | Endpoint | What it gives | Plan |
|---|---|---|---|
| `database.search(q)` | [`GET /v1/search`](https://tennisdatabaseapi.com/documentation/endpoints/search) | Players and tournaments together, by at least 2 letters of a name | Free |
| `database.coverage()` | [`GET /v1/meta/coverage`](https://tennisdatabaseapi.com/documentation/endpoints/coverage) | What is held, season by season | Free |
| `database.freshness()` | [`GET /v1/freshness`](https://tennisdatabaseapi.com/documentation/endpoints/freshness) | The newest day held of each kind of data | Free |
| `database.changes()` | [`GET /v1/changes`](https://tennisdatabaseapi.com/documentation/endpoints/changes) | Which matches were added, corrected or removed since a time | Paid |

### Your key

| Call | Endpoint | What it gives | Plan |
|---|---|---|---|
| `account.usage()` | [`GET /v1/usage`](https://tennisdatabaseapi.com/documentation/endpoints/usage) | Your plan, calls used, limits and the dates it reads | Free |

## Paging

Lists come a page at a time, up to 50 rows each. `items()` walks all of them, fetching as it goes, and `rows()` gives only the page in hand:

```java
Response matches = tennis.players.matches("pl_f560sfd7");
for (Row m : matches.items()) { ... }              // every match
for (Row m : matches.items(100)) { ... }           // the last 100
for (Response page : matches.pages()) { ... }      // page by page
```

Each page is one call. `rows()` and `items()` also find the rows of an answer that holds them beside other details, such as the weeks of a player's rankings.

## Errors

Every problem is a `TennisException`, which is unchecked. It carries `status()`, `code()` and `requestId()`, and each kind is a class of its own inside it:

| Exception | When |
|---|---|
| `TennisException.Authentication` | No key, or one the API does not know |
| `TennisException.UpgradeRequired` | The endpoint or the dates are on a bigger plan, which `planNeeded()` names |
| `TennisException.NotFound` | No such player, match, tournament or pair |
| `TennisException.Validation` | A parameter is missing, malformed or unknown; the message names it |
| `TennisException.RateLimited` | Too many calls this minute, and the retries ran out |
| `TennisException.QuotaExceeded` | The day's or month's calls are spent |
| `TennisException.Server` | Something went wrong on the API's side |
| `TennisException.NoAnswer` | No answer came back |

```java
try {
    Row match = tennis.matches.get("mt_9e5aq213").data();
} catch (TennisException.NotFound e) {
    System.out.println("No such match");
} catch (TennisException.UpgradeRequired e) {
    System.out.println(e.getMessage() + " " + e.planNeeded());
}
```

The API's own list is on the [errors page](https://tennisdatabaseapi.com/documentation/errors).

## Limits and retries

- Over the minute's limit, the client waits as long as the API asks, then tries again.
- Server errors and lost connections are tried twice more, with a growing wait.
- A spent quota, a bad request or a missing plan is thrown at once.
- `rateLimit()` on any answer holds the limits it reported, and `tennis.account.usage()` reads them in full without counting as a call.

The limits for each plan are on the [plans page](https://tennisdatabaseapi.com/pricing).

## Settings

```java
TennisDatabaseApi tennis = TennisDatabaseApi.builder()
        .key("your key")                         // or TENNIS_API_KEY
        .timeout(Duration.ofSeconds(30))         // for one call
        .retries(2)
        .longestWait(Duration.ofSeconds(60))     // a longer wait is thrown instead
        .build();
```

`transport(...)` takes a sender of your own, for a proxy, another HTTP library, or tests with no network. One client can be shared between threads.

Any path can also be asked for directly: `tennis.get("/v1/players/{id}/seasons", Map.of("id", "pl_f560sfd7"))`.

## Questions

**Is there a free tennis API?** Yes. A [free key](https://tennisdatabaseapi.com/documentation/quick-start) reads yesterday's results, the next two days' fixtures, the rankings, player profiles and champions, with no card.

**Does it have live tennis scores?** Yes, on the plans with live scores, through `tennis.matches.live()`. Each match says how many seconds old its score is.

**Does it cover the men's and the women's game?** Both, from Grand Slams to ITF events. Most calls take a `tour`, `"men"` or `"women"`.

**How far back do results go?** To the first Wimbledon in 1877. Matches with full statistics run mostly from 1991 for men and from 2017 for women.

**Does it work with Kotlin and Android?** With Kotlin on a server, yes. It uses Java's own HTTP client, which Android does not have, so an app there needs a `transport` of its own.

**Is there a client for another language?** Yes: [Python](https://github.com/TennisDatabaseAPI/python-sdk), [JavaScript](https://github.com/TennisDatabaseAPI/javascript-sdk), [PHP](https://github.com/TennisDatabaseAPI/php-sdk), [C#](https://github.com/TennisDatabaseAPI/csharp-sdk) and [R](https://github.com/TennisDatabaseAPI/r-sdk).

**Can an AI assistant use it?** Yes. The API has its own [MCP server](https://tennisdatabaseapi.com/documentation/mcp) for Claude and other assistants.

**Something is wrong or missing.** For the data or your account, use the [support page](https://tennisdatabaseapi.com/support). For this client, open an [issue](https://github.com/TennisDatabaseAPI/java-sdk/issues).

## Licence

The code is MIT licensed, see [LICENSE](LICENSE). The data is under the [API's terms](https://tennisdatabaseapi.com/terms).
