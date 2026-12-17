package io.github.chakyl.heliolib.time;

import net.minecraft.world.level.Level;

public class DayUtils {

    public static long getDay(Level level) {
        return getDay(level, 0);
    }

    public static long getDay(Level level, int offset) {
        return (long) (Math.floor((double) level.dayTime() / 24000) + offset);
    }

    public static boolean compareDay(long day, long checkedDay, int amount) {
        return day < checkedDay || day - checkedDay >= amount;
    }
}
