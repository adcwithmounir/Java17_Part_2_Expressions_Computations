public class SeasonWatchTime {
    public static void main(String[] args) {
        int perEpisode = 52;
        short episodes = 8;
        int season = perEpisode * episodes;
        System.out.println("Season: " + season);

        season += 30;
        System.out.println("With bonus: " + season);
        int hours = (int) (season / 60.0);
        System.out.println("Hours: " + hours);

        short likes = 32_000;
        likes += 1_000;
        System.out.println("Likes: " + likes);
    }
}
