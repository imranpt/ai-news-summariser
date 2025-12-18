import java.util.ArrayList;
import java.util.List;

public class HistoryManager {
    private List<Summary> summaries = new ArrayList<>();

    public void addSummary(Summary summary) {
        summaries.add(summary);
    }

    public void viewHistory() {
        if (summaries.isEmpty()) {
            System.out.println("No summaries available.");
            return;
        }
        for (Summary s : summaries) {
            System.out.println(s);
        }
    }

    public void clearHistory() {
        summaries.clear();
        System.out.println("History cleared.");
    }
}
