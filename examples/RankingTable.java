import com.tennisdatabaseapi.TennisDatabaseApi;
import com.tennisdatabaseapi.Row;
import java.util.Map;

/** The top of the singles rankings, with Elo beside it. Works on the free key. */
public class RankingTable {
    public static void main(String[] args) {
        TennisDatabaseApi tennis = new TennisDatabaseApi();
        for (Row r : tennis.rankings.current(args.length > 0 ? args[0] : "men", Map.of("limit", 20)).rows()) {
            System.out.printf("%3d  %-26s highest %-4s Elo %s%n", r.whole("rank"), r.text("player.name"), r.has("highest") ? r.text("highest") : "-", r.has("elo") ? r.text("elo") : "-");
        }
    }
}
