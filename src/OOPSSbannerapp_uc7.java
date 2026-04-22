/**
 * OOPSBannerApp
 * UC7: Banner using CharacterPattern class
 * 
 * @author Akshat
 * @version 7.0
 */

import java.util.HashMap;
import java.util.Map;

public class OOPSSbannerapp_uc7 {

    public static void main(String[] args) {

        Map<Character, CharacterPattern> patternMap = CharacterPatternMap.initializePatterns();

        String text = "OOPS";
        StringBuilder[] banner = new StringBuilder[7];

        // Initialize each line
        for (int i = 0; i < 7; i++) {
            banner[i] = new StringBuilder();
        }

        // Build banner dynamically
        for (char ch : text.toCharArray()) {
            CharacterPattern cp = patternMap.get(ch);

            for (int i = 0; i < 7; i++) {
                banner[i].append(cp.getPattern()[i]).append(" ");
            }
        }

        // Print banner
        for (StringBuilder line : banner) {
            System.out.println(line.toString());
        }
    }

    // CharacterPattern class
    static class CharacterPattern {
        private char character;
        private String[] pattern;

        public CharacterPattern(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    // Pattern Map class
    static class CharacterPatternMap {

        public static Map<Character, CharacterPattern> initializePatterns() {

            Map<Character, CharacterPattern> map = new HashMap<>();

            map.put('O', new CharacterPattern('O', new String[]{
                "*****",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                "*****"
            }));

            map.put('P', new CharacterPattern('P', new String[]{
                "*****",
                "*     *",
                "*     *",
                "*****",
                "*",
                "*",
                "*"
            }));

            map.put('S', new CharacterPattern('S', new String[]{
                "*****",
                "*",
                "*",
                "*****",
                "      *",
                "      *",
                "*****"
            }));

            return map;
        }
    }
}
