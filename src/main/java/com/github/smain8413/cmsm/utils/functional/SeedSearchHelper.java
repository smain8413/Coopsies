package com.github.smain8413.cmsm.utils.functional;

import java.security.InvalidParameterException;
import java.util.Arrays;
import java.util.Random;

public class SeedSearchHelper {
    private static final Random SEED_FILTER_RANDOM = new Random();

    public static long randomSeedFromMultiple(String lines) {
        String[] stringArr = lines.split("HIT ");
        int index = SEED_FILTER_RANDOM.nextInt(stringArr.length - 1);
        return parseSeed("HIT " + stringArr[index]);
    }

    public static long parseSeed(String line) {
//        if (!line.startsWith("HIT")) throw new InvalidParameterException("seedsearch line not a valid hit");
        String[] lineArray = line.split(" ");
//        System.out.println(lineArray);
        long seed = Long.parseLong(lineArray[1]);
//        System.out.println(seed);
        return seed;
    }

}
