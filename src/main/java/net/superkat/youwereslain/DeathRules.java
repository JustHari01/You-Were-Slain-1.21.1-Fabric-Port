package net.superkat.youwereslain;

public final class DeathRules {
    public static int delayTicks(int seconds) {
        return Math.clamp(seconds, 1, 100) * 20;
    }

    public static boolean needsFallback(boolean respawn, boolean title, boolean timer) {
        return !respawn && !title && !timer;
    }

    public static String message(String pattern, int ticks) {
        return pattern.replace("<time>", Integer.toString(Math.max(0, ticks + 19) / 20));
    }
}
