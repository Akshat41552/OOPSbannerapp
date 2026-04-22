/**
 * OOPSBannerApp
 * UC8: Banner using HashMap for pattern storage
 * 
 * @author Akshat
 * @version 8.0
 */

import java.util.HashMap;
import java.util.Map;

public class OOPSbannerapp_uc8 {

    public static void main(String[] args) {

        // Step 1: Create pattern map
        Map<Character, String[]> patternMap = new HashMap<>();

        patternMap.put('O', new String[]{
            "*****",
            "*     *",
            "*     *",
            "*     *",
            "*     *",
            "*     *",
            "*****"
        });

        patternMap.put('P', new String[]{
            "*****",
            "*     *",
            "*     *",
            "*****",
            "*",
            "*",
            "*"
        });

        patternMap.put('S', new String[]{
            "*****",
            "*",
            "*",
            "*****",
            "      *",
            "      *",
            "*****"
        });

        String text = "OOPS";

        StringBuilder[] banner = new StringBuilder[7];

        // Initialize lines
        for (int i = 0; i < 7; i++) {
            banner[i] = new StringBuilder();
        }

        // Build banner
        for (char ch : text.toCharArray()) {
            String[] pattern = patternMap.get(ch);

            for (int i = 0; i < 7; i++) {
                banner[i].append(pattern[i]).append(" ");
            }
        }

        // Print banner
        for (StringBuilder line : banner) {
            System.out.println(line.toString());
        }
    }
}
