public class OOPSBannerApp {

    // Height of characters
    static final int HEIGHT = 5;

    public static void main(String[] args) {

        // Get patterns using static helper methods
        String[] O = getO();
        String[] P = getP();
        String[] S = getS();

        // Print banner using loop rendering
        for (int i = 0; i < HEIGHT; i++) {
            System.out.println(O[i] + "  " + O[i] + "  " + P[i] + "  " + S[i]);
        }
    }

    // Static method to generate O pattern
    public static String[] getO() {
        return new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        };
    }

    // Static method to generate P pattern
    public static String[] getP() {
        return new String[]{
                "**** ",
                "*   *",
                "**** ",
                "*    ",
                "*    "
        };
    }

    // Static method to generate S pattern
    public static String[] getS() {
        return new String[]{
                " ****",
                "*    ",
                " *** ",
                "    *",
                "**** "
        };
    }
}