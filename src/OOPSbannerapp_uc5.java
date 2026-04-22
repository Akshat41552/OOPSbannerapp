/**
 * OOPSBannerApp
 * UC5: Concise banner initialization using String.join()
 * 
 * @author Akshat
 * @version 5.0
 */

public class OOPSbannerapp_uc5 {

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

        for (String line : banner) {
            System.out.println(line);
        }
    }
}