public class BingeCounter {
    public static void main(String[] args) {
        int watched = 0;
        boolean paused = false;
        System.out.println(++watched);
        System.out.println(watched++);
        System.out.println(watched);

        paused = !paused;
        System.out.println("Paused: " + paused);

        int rewind = -watched;
        System.out.println("Rewind: " + rewind);
        System.out.println(--watched);
    }
}
