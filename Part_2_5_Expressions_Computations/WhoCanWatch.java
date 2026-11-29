public class WhoCanWatch {
    public static void main(String[] args) {
        int age = 15, minAge = 16;
        boolean premium = true;
        boolean adult = age >= minAge;
        boolean canWatch = adult || premium;
        System.out.println("Adult: " + adult);
        System.out.println("Can watch: " + canWatch);

        String pin = null;
        boolean locked = pin != null && pin.length() == 4;
        System.out.println("Locked: " + locked);

        Number length = 125;
        if (length instanceof Integer) {
            System.out.println((Integer) length + " min");
        }
    }
}
