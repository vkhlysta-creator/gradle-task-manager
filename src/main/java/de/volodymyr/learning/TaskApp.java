package de.volodymyr.learning;

import org.apache.commons.lang3.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

public class TaskApp {

    public static String capitalization(List<String> list) {
        return list.stream()
                .map(StringUtils::capitalize)
                .collect(Collectors.joining(", "));
    }

    public static void printStatus() {
        System.out.println("Gradle is Working!");


    }

}
