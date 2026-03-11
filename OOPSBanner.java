/**
 * OOPSBanner application that displays a banner using ASCII art.
 * Demonstrates inner static classes, encapsulation, and modular design.
 */
public class OOPSBanner {

    /**
     * Inner static class that maps a character to its ASCII art pattern.
     * Encapsulates character and pattern data with immutable state via getters.
     */
    static class CharacterPatternMap {
        private final Character character;
        private final String[] pattern;

        /**
         * Constructs a CharacterPatternMap with a given character and its pattern.
         *
         * @param character the character this map represents
         * @param pattern   the 7-line ASCII art pattern for the character
         */
        CharacterPatternMap(Character character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        /**
         * Returns the character this map represents.
         *
         * @return the mapped character
         */
        public Character getCharacter() {
            return character;
        }

        /**
         * Returns the ASCII art pattern for this character.
         *
         * @return the 7-line pattern array
         */
        public String[] getPattern() {
            return pattern;
        }
    }

    /**
     * Creates and returns an array of CharacterPatternMap objects
     * for letters O, P, S, and space.
     *
     * @return array of CharacterPatternMap objects
     */
    public static CharacterPatternMap[] createCharacterPatternMaps() {
        CharacterPatternMap[] characterPatternMap = new CharacterPatternMap[4];

        characterPatternMap[0] = new CharacterPatternMap('O', new String[]{
            " OOO ",
            "O   O",
            "O   O",
            "O   O",
            "O   O",
            "O   O",
            " OOO "
        });

        characterPatternMap[1] = new CharacterPatternMap('P', new String[]{
            "PPP  ",
            "P   P",
            "P  P ",
            "PPP  ",
            "P    ",
            "P    ",
            "P    "
        });

        characterPatternMap[2] = new CharacterPatternMap('S', new String[]{
            "   SSS  ",
            " S      ",
            "  S     ",
            "    SSS ",
            "       S",
            "      S ",
            "  SSS  "
        });

        characterPatternMap[3] = new CharacterPatternMap(' ', new String[]{
            "     ",
            "     ",
            "     ",
            "     ",
            "     ",
            "     ",
            "     "
        });

        return characterPatternMap;
    }

    /**
     * Retrieves the ASCII art pattern for the given character
     * by searching through the CharacterPatternMap array.
     *
     * @param ch       the character to look up
     * @param charMaps the array of CharacterPatternMap objects to search
     * @return the pattern array for the matched character, or null if not found
     */
    public static String[] getCharacterPattern(char ch, CharacterPatternMap[] charMaps) {
        for (CharacterPatternMap map : charMaps) {
            if (map.getCharacter() == ch) {
                return map.getPattern();
            }
        }
        return null;
    }

    /**
     * Prints the full ASCII art banner for the given message
     * by assembling each row across all characters using StringBuilder.
     *
     * @param message  the string message to render as a banner
     * @param charMaps the array of CharacterPatternMap objects used for lookup
     */
    public static void printMessage(String message, CharacterPatternMap[] charMaps) {
        for (int line = 0; line < 7; line++) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < message.length(); i++) {
                String[] pattern = getCharacterPattern(message.charAt(i), charMaps);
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

    /**
     * Entry point of the OOPSBanner application.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("Welcome to OOPSBanner application");
        CharacterPatternMap[] charMaps = createCharacterPatternMaps();
        printMessage("OOPS", charMaps);
    }
}