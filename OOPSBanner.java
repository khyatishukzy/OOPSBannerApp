public class OOPSBanner {
    public static void main(String[] args) {
        System.out.println("Welcome to OOPSBanner application");
        printOOPSBannerWithJoin();
    }

    public static String[] buildLetterO() {
        return new String[]{
            " OOO ",
            "O   O",
            "O   O",
            "O   O",
            "O   O",
            "O   O",
            " OOO "
        };
    }

    public static String[] buildLetterP() {
        return new String[]{
            "PPP  ",
            "P   P",
            "P  P ",
            "PPP  ",
            "P    ",
            "P    ",
            "P    "
        };
    }

    public static String[] buildLetterS() {
        return new String[]{
            "   SSS  ",
            " S      ",
            "  S     ",
            "    SSS ",
            "       S",
            "      S ",
            "  SSS  "
        };
    }

    public static void printOOPSBannerWithJoin() {
        String[] o1 = buildLetterO();
        String[] o2 = buildLetterO();
        String[] p  = buildLetterP();
        String[] s  = buildLetterS();

        String[] banner = {
            String.join("  ", o1[0], o2[0], p[0], s[0]),
            String.join("  ", o1[1], o2[1], p[1], s[1]),
            String.join("  ", o1[2], o2[2], p[2], s[2]),
            String.join("  ", o1[3], o2[3], p[3], s[3]),
            String.join("  ", o1[4], o2[4], p[4], s[4]),
            String.join("  ", o1[5], o2[5], p[5], s[5]),
            String.join("  ", o1[6], o2[6], p[6], s[6]),
        };

        for (String line : banner) {
            System.out.println(line);
        }
    }
}