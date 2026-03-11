public class OOPSBanner {

    static class CharacterPatternMap {
        private final Character character;
        private final String[] pattern;

        CharacterPatternMap(Character character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public Character getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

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

    public static String[] getCharacterPattern(char ch, CharacterPatternMap[] charMaps) {
        for (CharacterPatternMap map : charMaps) {
            if (map.getCharacter() == ch) {
                return map.getPattern();
            }
        }
        return null;
    }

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
    public static void main(String[] args) {
        System.out.println("Welcome to OOPSBanner application");
        CharacterPatternMap[] charMaps = createCharacterPatternMaps();
        printMessage("OOPS", charMaps);
    }
}