package lotto.support;

import java.util.List;

public class InputValidator {
    public static String checkBlank(String raw, String message) {
        if (raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException("[ERROR] " + message);
        }
        return raw.trim();
    }

    public static int parseToInt(String input, String message) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] " + message);
        }
    }

    public static void validateRange(int number, int min, int max, String message) {
        if (number < min || number > max) {
            throw new IllegalArgumentException("[ERROR] " + message);
        }
    }

    public static void validateDuplicate(List<Integer> numbers, String message) {
        long uniqueCount = numbers.stream().distinct().count();
        if (uniqueCount != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] " + message);
        }
    }
}
