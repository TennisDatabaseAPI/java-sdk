import com.tennisdatabaseapi.TennisDatabaseApi;
import com.tennisdatabaseapi.Row;

/** One season of a tournament, round by round. Needs a paid plan. */
public class TournamentDraw {
    public static void main(String[] args) {
        TennisDatabaseApi tennis = new TennisDatabaseApi();
        String id = args.length > 1 ? args[0] : "tn_1d50xrzv";
        Row draw = tennis.tournaments.draw(id, args.length > 1 ? Integer.parseInt(args[1]) : 2026).data();
        System.out.println(draw.text("tournament.name") + " " + draw.text("season") + (draw.has("champion.name") ? ", won by " + draw.text("champion.name") : ""));
        for (Row r : draw.rows("rounds")) {
            System.out.println("\n" + (r.has("round") ? r.text("round").replace('_', ' ') : "round not known") + ": " + r.rows("matches").size() + " matches");
            for (Row m : r.rows("matches").subList(0, Math.min(4, r.rows("matches").size()))) {
                System.out.println("  " + m.text("winner.name") + " beat " + m.text("loser.name") + "  " + m.text("score"));
            }
        }
    }
}
