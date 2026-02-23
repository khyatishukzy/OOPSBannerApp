public class OOPSBanner {
    public static void main(String[] args) {
        System.out.println("Welcome to OOPSBanner application");
        printOOPSBannerWithJoin();
    }
    
    public static void printOOPSBannerWithJoin() {
        String line1 = "O   O  O   O  PPP   SSS";
        String line2 = "O   O  O   O  P  P S   ";
        String line3 = "O   O  O   O  PPP   SSS";
        String line4 = "O   O  O   O  P       S";
        String line5 = " OOO    OOO   P    SSS ";
        
        String banner = String.join("\n", line1, line2, line3, line4, line5);
        System.out.println(banner);
    }
}