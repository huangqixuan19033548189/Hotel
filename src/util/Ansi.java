package util;

public class Ansi {
    public static final String RESET = "\033[0m";
    public static final String BOLD = "\033[1m";
    public static final String DIM = "\033[2m";
    public static final String ITALIC = "\033[3m";
    public static final String UNDERLINE = "\033[4m";
    public static final String BLINK = "\033[5m";
    public static final String INVERSE = "\033[7m";
    public static final String HIDDEN = "\033[8m";
    public static final String STRIKE = "\033[9m";
    public static final String RED = "\033[31m";
    public static final String GREEN = "\033[32m";
    public static final String YELLOW = "\033[33m";
    public static final String BLUE = "\033[34m";
    public static final String MAGENTA = "\033[35m";
    public static final String CYAN = "\033[36m";
    public static final String WHITE = "\033[37m";
    public static final String BRIGHT_RED = "\033[91m";
    public static final String BRIGHT_GREEN = "\033[92m";
    public static final String BRIGHT_BLUE = "\033[94m";
    public static final String BG_RED = "\033[41m";
    public static final String BG_GREEN = "\033[42m";
    public static final String BG_YELLOW = "\033[43m";
    public static final String BG_BLUE = "\033[44m";

    public static String fg256(int code) {
        return String.format("\033[38;5;%dm", code);
    }

    public static String bg256(int code) {
        return String.format("\033[48;5;%dm", code);
    }

    public static String fgRGB(int r, int g, int b) {
        return String.format("\033[38;2;%d;%d;%dm", r, g, b);
    }

    public static String bgRGB(int r, int g, int b) {
        return String.format("\033[48;2;%d;%d;%dm", r, g, b);
    }
}