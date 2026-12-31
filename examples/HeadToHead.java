import com.tennisdatabaseapi.TennisDatabaseApi;
import com.tennisdatabaseapi.Response;
import com.tennisdatabaseapi.Row;

/** Two players' record against each other. Needs a paid plan. */
public class HeadToHead {
    public static void main(String[] args) {
        TennisDatabaseApi tennis = new TennisDatabaseApi();
        String[] asked = args.length > 1 ? args : new String[] {"zverev", "shelton"};
        Row[] who = new Row[2];
        for (int i = 0; i < 2; i++) {
            // Several players share a surname: take the one ranked highest now.
            long best = Long.MAX_VALUE;
            for (Row p : tennis.players.search(asked[i]).rows()) {
                long rank = p.has("ranking.current") ? p.whole("ranking.current") : Long.MAX_VALUE - 1;
                if (rank < best) {
                    best = rank;
                    who[i] = p;
                }
            }
            if (who[i] == null) {
                System.err.println("No player found for " + asked[i]);
                return;
            }
        }
        Response meetings = tennis.players.headToHead(who[0].text("id"), who[1].text("id"));
        Row wins = meetings.meta().row("wins");
        System.out.println(who[0].text("full_name") + " " + wins.text(who[0].text("id")) + " - " + wins.text(who[1].text("id")) + " " + who[1].text("full_name"));
        for (Row m : meetings.items()) {
            System.out.println(m.text("date") + "  " + m.text("tournament.name") + "  " + m.text("winner.name") + " " + m.text("score"));
        }
    }
}
