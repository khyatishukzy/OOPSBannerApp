public class OOPSBanner {
    public static void main(String[] args) {
        System.out.println("Welcome to OOPSBanner application");
        printOOPSBannerWithJoin();
    }
    
    public static void printOOPSBannerWithJoin() {
        String[] banner = {
            String.join("  ", " OOO ", " OOO ", "PPP  ", "   SSS  "),
            String.join("  ", "O   O", "O   O", "P   P", " S      "),
            String.join("  ", "O   O", "O   O", "P  P ", "  S     "),
            String.join("  ", "O   O", "O   O", "PPP  ", "    SSS "),
            String.join("  ", "O   O", "O   O", "P    ", "       S"),
            String.join("  ", "O   O", "O   O", "P    ", "      S "),
            String.join("  ", " OOO ", " OOO ", "P    ", "  SSS  "),
        };
        
        for (String line : banner) {
            System.out.println(line);
        }
    }
}