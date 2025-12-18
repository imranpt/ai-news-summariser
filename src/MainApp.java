// SID : 2370987
// TEAM : IMRAN, EMMANUAL JEWEL JOHNSON, ANANDHAKRISHNAN, ALVYN --010-1 COMPONENT


import java.util.*;

public class MainApp {
    private static Scanner scanner = new Scanner(System.in);
    private static HistoryManager history = new HistoryManager();
    private static FavoritesManager favorites = new FavoritesManager();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n--- AI News Summariser ---");
            System.out.println("1. Add News Article (Text)");
            System.out.println("2. View History");
            System.out.println("3. Clear History");
            System.out.println("4. View Favorites");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> addNewsArticle();
                case 2 -> history.viewHistory();
                case 3 -> history.clearHistory();
                case 4 -> favorites.viewFavorites();
                case 5 -> running = false;
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void addNewsArticle() {
        System.out.print("Enter news title: ");
        String title = scanner.nextLine();
        System.out.print("Enter article content: ");
        String content = scanner.nextLine();

        NewsSource news = new NewsSource(UUID.randomUUID().toString(), title, content, new Date());
        Summary summary = AIProcessor.processNews(news);
        history.addSummary(summary);

        System.out.println("\nGenerated Summary:");
        System.out.println(summary);

        System.out.print("Save to favorites? (yes/no): ");
        String save = scanner.nextLine();
        if (save.equalsIgnoreCase("yes")) {
            favorites.saveToFavorites(summary);
        }
    }
}
