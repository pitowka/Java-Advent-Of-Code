package aoc;

import java.io.InputStream;
import java.util.Objects;
import java.util.Scanner;
import java.util.stream.Stream;

public interface ResourceLines {

    static Stream<String> lines(String resourcePath){
        return lines(resourcePathAsInputStream(resourcePath));
    }

    static Stream<String> lines(InputStream is){
        return new Scanner(
            Objects.requireNonNull(is))
            .useDelimiter("\n")
            .tokens();
    }

    static String asString(String resourcePath){
        return asString(resourcePathAsInputStream(resourcePath));
    }

    static String asString(InputStream is){
        return new Scanner(
            Objects.requireNonNull(is))
            .useDelimiter("\\Z")
            .next();
    }

    private static InputStream resourcePathAsInputStream(String resourcePath) {
        return ResourceLines.class.getResourceAsStream(resourcePath);
    }
}
