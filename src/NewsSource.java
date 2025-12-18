import java.util.Date;

public class NewsSource {
    private String sourceID;
    private String title;
    private String content;
    private Date dateAdded;

    public NewsSource(String sourceID, String title, String content, Date dateAdded) {
        this.sourceID = sourceID;
        this.title = title;
        this.content = content;
        this.dateAdded = dateAdded;
    }

    public String getContent() {
        return content;
    }

    public String getTitle() {
        return title;
    }

    public String getSourceID() {
        return sourceID;
    }

    @Override
    public String toString() {
        return title + " (" + dateAdded + ")";
    }
}
