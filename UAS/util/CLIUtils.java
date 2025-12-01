package util;

import java.util.*;

public class CLIUtils {
    private static Scanner sc;

    static {
        sc = new Scanner(System.in);
    }

    public static String getString() {
        return sc.nextLine();
    }

    public static int getInt() {
        return sc.nextInt();
    }
}