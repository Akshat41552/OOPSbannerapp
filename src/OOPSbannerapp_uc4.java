/**
 * OOPSBannerApp
 * UC4: Print "OOPS" banner using Array and Loop
 * 
 * @author Akshat
 * @version 4.0
 */

public class OOPSbannerapp_uc4 {

    public static void main(String[] args) {

        String[] banner = {

            String.join(" ", "*****", "  *****", "  *****", "  *****"),
            String.join(" ", "*     *", "*     *", "*     *", "*     *"),
            String.join(" ", "*     *", "*     *", "*     *", "*     *"),
            String.join(" ", "*     *", "*     *", "*****", "  *****"),
            String.join(" ", "*     *", "*     *", "*", "      *"),
            String.join(" ", "*     *", "*     *", "*", "      *"),
            String.join(" ", "*****", "  *****", "*", "      *****")

        };

        // Loop to print banner
        for (String line : banner) {
            System.out.println(line);
        }
    }
}