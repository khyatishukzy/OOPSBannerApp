import java.util.HashMap;
import java.util.Map;

public class OOPSBanner {


    public static HashMap<Character, String[]> createCharacterPatternMaps() {
        HashMap<Character, String[]> charMap = new HashMap<>();

        charMap.put('O', new String[]{
            " OOO ",
            "O   O",
            "O   O",
            "O   O",
            "O   O",
            "O   O",
            " OOO "
        });

        charMap.put('P', new String[]{
            "PPP  ",
            "P   P",
            "P  P ",
            "PPP  ",
            "P    ",
            "P    ",
            "P    "
        });

        charMap.put('S', new String[]{
            "   SSS  ",
            " S      ",
            "  S     ",
            "    SSS ",
            "       S",
            "      S ",
            "  SSS  "
        });

        charMap.put(' ', new String[]{
            "     ",
            "     ",
            "     ",
            "     ",
            "     ",
            "     ",
            "     "
        });

        return charMap;
    }


    public static String[] getCharacterPattern(char ch, HashMap<Character, String[]> charMap) {
        return charMap.get(ch);
    }

    public static void printMessage(String message, HashMap<Character, String[]> charMap) {
        for (int line = 0; line < 7; line++) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < message.length(); i++) {
                String[] pattern = getCharacterPattern(message.charAt(i), charMap);
                if (pattern != null) {
                    if (sb.length() > 0) {
                        sb.append("  ");
                    }
                    sb.append(pattern[line]);
                }
            }
            System.out.println(sb.toString());
        }
    }

    public static void main(String[] args) {
        System.out.println("Welcome to OOPSBanner application");
        HashMap<Character, String[]> charMap = createCharacterPatternMaps();
        printMessage("OOPS", charMap);
    }
}