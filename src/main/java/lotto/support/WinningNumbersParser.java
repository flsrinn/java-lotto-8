package lotto.support;

import java.util.ArrayList;
import java.util.List;

public class WinningNumbersParser {
    public static List<Integer> parse(String raw) {
        String trimmed = checkBlank(raw);
        List<Integer> numbers = new ArrayList<>();
        return numbers;
    }

    private static String checkBlank(String raw) {
        if(raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 구입 금액을 입력해 주세요.");
        }
        return raw.trim();
    }
}
