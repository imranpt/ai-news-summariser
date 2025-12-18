import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AIProcessor {
    public static Summary processNews(NewsSource news) {
        String text = news.getContent();

        // Simulated NLP logic
        List<String> keyPoints = Arrays.asList(
                "Point 1 from article",
                "Point 2 from article",
                "Point 3 from article"
        );

        String detailedSummary = "This is a generated summary for the article titled '" + news.getTitle() + "'.";

        List<String> tags = analyseInfoTags(text);

        return new Summary(java.util.UUID.randomUUID().toString(), news, keyPoints, detailedSummary, tags);
    }

    public static List<String> analyseInfoTags(String newsText) {
        List<String> tags = new ArrayList<>();
        // Simulate tag analysis
        if (newsText.contains("fake")) tags.add("Misinformation");
        if (newsText.contains("bias")) tags.add("Bias");
        tags.add("Fact Checked");
        return tags;
    }
}
