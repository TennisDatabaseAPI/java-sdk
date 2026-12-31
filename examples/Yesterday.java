import com.tennisdatabaseapi.TennisDatabaseApi;
import com.tennisdatabaseapi.Row;
import java.util.Map;

/** Yesterday's tennis results. Works on the free key. */
public class Yesterday {
    public static void main(String[] args) {
        TennisDatabaseApi tennis = new TennisDatabaseApi();
        String tournament = "";
        for (Row m : tennis.matches.yesterday(Map.of("tour", args.length > 0 ? args[0] : "men")).items()) {
            if (!tournament.equals(m.text("tournament.name"))) {
                tournament = String.valueOf(m.text("tournament.name"));
                System.out.println("\n" + tournament);
            }
            System.out.println("  " + m.text("winner.name") + " beat " + m.text("loser.name") + "  " + (m.has("score") ? m.text("score") : m.text("status")));
        }
        if (tournament.isEmpty()) System.out.println("No matches finished yesterday.");
    }
}
