import java.util.ArrayList;
import java.util.List;

public class FavoritesManager {
    private List<Summary> favoriteSummaries = new ArrayList<>();

    public void saveToFavorites(Summary summary) {
        favoriteSummaries.add(summary);
        System.out.println("Saved to favorites.");
    }

    public void viewFavorites() {
        if (favoriteSummaries.isEmpty()) {
            System.out.println("No favorite summaries.");
            return;
        }
        for (Summary s : favoriteSummaries) {
            System.out.println(s);
        }
    }
}
