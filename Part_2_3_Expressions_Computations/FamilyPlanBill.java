public class FamilyPlanBill {
    public static void main(String[] args) {
        int monthly = 15;
        int months = 7;
        int total = monthly * months;
        System.out.println("Total: " + total);

        int profiles = 4;
        System.out.println("Each: " + total / profiles);
        System.out.println("Left: " + total % profiles);

        System.out.println("Exact: " + total / 4.0);
        short screens = 2;
        var allScreens = screens * profiles;
        System.out.println("Screens: " + allScreens);
    }
}
