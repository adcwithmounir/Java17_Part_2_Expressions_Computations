public class HomeScreenLabel {
    public static void main(String[] args) {
        boolean premium = true;
        int price = premium ? 15 : 10;
        System.out.println("Price: $" + price);

        double rating = 7.4;
        String badge = rating >= 8 ? "Top" : (rating >= 6 ? "Good" : "New");
        System.out.println("Badge: " + badge);

        int episodes = 1;
        String label = episodes + (episodes == 1 ? " episode" : " episodes");
        System.out.println(badge + " | " + label + " | $" + price);
    }
}
