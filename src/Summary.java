import java.util.List;

public class Summary {
    private String summaryID;
    private NewsSource newsSource;
    private List<String> keyPoints;
    private String detailedSummary;
    private List<String> tags;

    public Summary(String summaryID, NewsSource newsSource, List<String> keyPoints, String detailedSummary, List<String> tags) {
        this.summaryID = summaryID;
        this.newsSource = newsSource;
        this.keyPoints = keyPoints;
        this.detailedSummary = detailedSummary;
        this.tags = tags;
    }

    @Override
    public String toString() {
        return "Summary for: " + newsSource.getTitle() +
                "\nKey Points: " + keyPoints +
                "\nSummary: " + detailedSummary +
                "\nTags: " + tags + "\n";
    }
}
