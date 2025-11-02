package lotto.support;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class WinningNumbersParser {
    public static List<Integer> parse(String raw) {
        String trimmed = checkBlank(raw);
        List<String> tokens = splitByComma(trimmed);
        validateCount(tokens);
        List<Integer> numbers = convertToIntegers(tokens);
        validateRange(numbers);
        validateDuplicate(numbers);
        return numbers;
    }

    private static String checkBlank(String raw) {
        if (raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 구입 금액을 입력해 주세요.");
        }
        return raw.trim();
    }

    private static List<String> splitByComma(String input) {
        String[] parts = input.split(",");
        List<String> tokens = new ArrayList<>();

        for (String part : parts) {
            String trimmed = part.trim();
            tokens.add(trimmed);
        }

        return tokens;
    }

    private static void validateCount(List<String> tokens) {
        if (tokens.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개의 숫자여야 합니다.");
        }
    }

    private static List<Integer> convertToIntegers(List<String> tokens) {
        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            try {
                int number = Integer.parseInt(token);
                numbers.add(number);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자만 입력 가능합니다.");
            }
        }

        return numbers;
    }

    private static void validateRange(List<Integer> numbers) {
        for (int number : numbers) {
            if (number < 1 || number > 45) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }
    }

    private static void validateDuplicate(List<Integer> numbers) {
        HashSet<Integer> unique = new HashSet<>(numbers);
        if (unique.size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호에 중복된 숫자가 있습니다.");
        }
    }
}
