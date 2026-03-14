import java.util.ArrayList;
import java.util.List;

public class BannerApp {

    // Static inner class to store one character and its banner pattern
    static class CharacterPatternMap {
        private char character;
        private String[] pattern;

        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    // Method to create and return all supported character patterns
    public static List<CharacterPatternMap> createPatternLibrary() {
        List<CharacterPatternMap> patterns = new ArrayList<>();

        patterns.add(new CharacterPatternMap('O', new String[]{
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        }));

        patterns.add(new CharacterPatternMap('P', new String[]{
                "****** ",
                "*     *",
                "****** ",
                "*      ",
                "*      "
        }));

        patterns.add(new CharacterPatternMap('S', new String[]{
                " ******",
                "*      ",
                " ***** ",
                "      *",
                "****** "
        }));

        return patterns;
    }

    // Method to get the pattern for a character
    public static String[] getPatternForChar(char ch, List<CharacterPatternMap> patterns) {
        for (CharacterPatternMap cp : patterns) {
            if (cp.getCharacter() == Character.toUpperCase(ch)) {
                return cp.getPattern();
            }
        }
        return null;
    }

    // Method to print banner word horizontally
    public static void printBanner(String word, List<CharacterPatternMap> patterns) {
        if (word == null || word.isEmpty()) {
            System.out.println("Word cannot be empty.");
            return;
        }

        int rows = 5; // all patterns use 5 rows

        for (int row = 0; row < rows; row++) {
            StringBuilder line = new StringBuilder();

            for (int i = 0; i < word.length(); i++) {
                char ch = word.charAt(i);
                String[] pattern = getPatternForChar(ch, patterns);

                if (pattern != null) {
                    line.append(pattern[row]).append("  ");
                } else {
                    line.append("???????  ");
                }
            }

            System.out.println(line);
        }
    }

    public static void main(String[] args) {
        List<CharacterPatternMap> patternLibrary = createPatternLibrary();
        printBanner("OOPS", patternLibrary);
    }
}