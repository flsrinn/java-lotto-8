package lotto.support;

import java.util.List;

public class BonusNumberParser {

    public static int parse(String raw, List<Integer> winningNumbers) {
        String trimmed = checkBlank(raw);
        int bonus = parseToInt(trimmed);
        return bonus;
    }

    private static String checkBlank(String raw) {
        if (raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호를 입력해 주세요.");
        }
        return raw.trim();
    }

    private static int parseToInt(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 정수만 입력 가능합니다.");
        }
    }
}
