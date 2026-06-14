package pl.kiraga.example.coursera.utils;

import org.jspecify.annotations.NonNull;

import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

public class RandomStringGenerator {

    private static final String CHARS = "abcdefghijklmnopqrstuvwxyz";

    public static @NonNull String alphabetic(int length) {

        String result = ThreadLocalRandom.current().ints(length, 0, CHARS.length())
                .mapToObj(CHARS::charAt)
                .map(Object::toString)
                .collect(Collectors.joining());

        return result;

    }

    public static String capitalizedAlphabetic(int length) {

        String result = alphabetic(length);

        if (result.isEmpty()) {
            return result;
        }

        return capitalizeFirst(result);

    }

    private static @NonNull String capitalizeFirst(String result) {
        return result.substring(0, 1).toUpperCase() + result.substring(1);
    }

}
