public class WatchTime {
    public static void main(String[] args) {
        int episodes = 8, length = 45, intro = 2;
        System.out.println("Total: " + episodes * length);

        int wrong = episodes * length - intro;
        int net = episodes * (length - intro);
        System.out.println("Wrong: " + wrong);
        System.out.println("Net: " + net);

        int hours = net / 60, minutes = net % 60;
        System.out.println(hours + " h " + minutes + " min");
    }
}
