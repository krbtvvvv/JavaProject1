public class Console {
    static final String RESET  = "\u001B[0m";
    static final String RED    = "\u001B[31m";
    static final String GREEN  = "\u001B[32m";
    static final String YELLOW = "\u001B[33m";
    static final String BLUE   = "\u001B[34m";
    static final String PURPLE = "\u001B[35m";
    static final String CYAN   = "\u001B[36m";
    static final String WHITE  = "\u001B[37m";
    static final String BOLD   = "\u001B[1m";

    static void clear() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static void line(int len, String color) {
        System.out.println(color + "=".repeat(len) + RESET);
    }

    static void header(String title) {
        int len = 72;
        line(len, CYAN);
        int pad = Math.max(0, (len - title.length()) / 2);
        System.out.println(CYAN + "|" + " ".repeat(pad)
                + BOLD + WHITE + title + RESET
                + " ".repeat(Math.max(0, len - title.length() - pad))
                + CYAN + "|" + RESET);
        line(len, CYAN);
    }

    static void subHeader(String title) {
        System.out.println();
        System.out.println(BOLD + YELLOW + ">> " + title + RESET);
        line(72, YELLOW);
    }

    static void success(String msg) { System.out.println(GREEN  + "[OK] " + msg + RESET); }
    static void error(String msg)   { System.out.println(RED    + "[!] " + msg + RESET); }
    static void warning(String msg) { System.out.println(YELLOW + "[?] " + msg + RESET); }
    static void info(String msg)    { System.out.println(CYAN   + "[i] " + msg + RESET); }

    static void menuItem(int num, String text) {
        System.out.printf("  %s[%d]%s %s%n", BOLD + BLUE, num, RESET, text);
    }
}