public class OOPSBanner {
    public static void main(String[] args) {
        System.out.println("Welcome to OOPSBanner application");
        printOOPSBannerWithJoin();
    }
    
    public static void printOOPSBannerWithJoin() {
        String[] letter1 = {" OOO ",
                            "O   O",
                            "O   O",
                            "O   O",
                            "O   O",
                            "O   O",
                            " OOO ",
        };
        String[] letter2 ={" OOO ",
                           "O   O",
                           "O   O",
                           "O   O",
                           "O   O",
                           "O   O",
                           " OOO ",

        };
        String[] letter3 = {"PPP  ",
                            "P   P",
                            "P  P ",
                            "PPP  ",
                            "P    ",
                            "P    ",
                            "P    ",

        };
        String[] letter4 = {"   SSS  ",
                            " S      ",
                            "  S     ",
                            "    SSS ",
                            "       S",
                            "      S",
                            "  SSS  ",

        };
        for(int i = 0; i<7; i++){
            String banner = String.join("  ", letter1[i], letter2[i], letter3[i], letter4[i]);
            System.out.println(banner);

        }

    }
}