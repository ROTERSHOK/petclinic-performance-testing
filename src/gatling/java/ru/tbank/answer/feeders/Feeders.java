package ru.tbank.answer.feeders;

import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.stream.Stream;

public class Feeders {

    private static final String CHAR_POOL = "ZXCVB12345";
    private static final Random random = new Random();

    public static final Iterator<Map<String, Object>> randomNameFeeder = Stream.generate(() -> {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 20; i++) {
            sb.append(CHAR_POOL.charAt(random.nextInt(CHAR_POOL.length())));
        }
        return Map.of("randomName", (Object) sb.toString());
    }).iterator();
}
