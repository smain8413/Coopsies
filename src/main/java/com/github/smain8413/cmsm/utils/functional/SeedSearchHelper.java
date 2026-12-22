package com.github.smain8413.cmsm.utils.functional;

import com.github.smain8413.cmsm.Cmsm;
import org.apache.commons.lang3.ArrayUtils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.security.InvalidParameterException;
import java.util.Arrays;
import java.util.Random;

public class SeedSearchHelper {
    private static final Random SEED_FILTER_RANDOM = new Random();
    public static int MAX_SEEDSEARCH_CHARS = 50000;

    public static long randomSeedFromMultiple(String lines) {
        String[] stringArr = lines.split("HIT ");
        int index = SEED_FILTER_RANDOM.nextInt(stringArr.length - 1);
        return parseSeed("HIT " + stringArr[index]);
    }

    public static long parseSeed(String line) {
        String[] lineArray = line.split(" ");
        long seed = Long.parseLong(lineArray[1]);
        return seed;
    }

    public static String getSeedLinesFromArgs(String[] args) throws IOException {
        String[] commandArgs = new String[]{Cmsm.SEEDSEARCH_PATH};
        commandArgs = ArrayUtils.addAll(commandArgs, args);
        ProcessBuilder pb = new ProcessBuilder(commandArgs);
        Process p = pb.start();
        BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
        StringBuilder builder = new StringBuilder();
        String line;
        while ( (line = reader.readLine()) != null) {
            builder.append(line);
            if (builder.length() > MAX_SEEDSEARCH_CHARS) {
                break;
            }
            System.out.println(line);
        }
        System.out.println(new String(p.getErrorStream().readAllBytes()));

        return builder.toString();
    }

}
