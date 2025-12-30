import java.util.ArrayList;

public class ContentDemo {
    public static void main(String[] args) {
        ArrayList<ContentItem> items = new ArrayList<>();

        items.add(new VideoLecture("Introduction to Java and IDE ", 2023, 13, "HD"));
        items.add(new VideoLecture("Object-Oriented Programming: Encapsulation ", 2022, 18, "HD"));

        items.add(new PodcastEpisode("No. 192. STRANGER THINGS", 2025, 90, "Right Hemisphere of the Introvert"));
        items.add(new PodcastEpisode("TWITCH PROMOTION, GUN5 DISBAND, 2025 RESULTS", 2025, 105, "Insilio"));

        int currentYear = java.time.Year.now().getValue();

        for (ContentItem item : items) {
            System.out.println(item.toString() + " | licenseCost=" + item.getLicenseCost(currentYear));

            if (item instanceof Downloadable) {
                Downloadable d = (Downloadable) item;
                d.download();
                System.out.println("Max downloads/day: " + d.getMaxDownloadsPerDay());
            }

            System.out.println();
        }
    }
}