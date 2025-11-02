package lotto.support;

import java.util.List;

public class BonusNumberParser {

    public static int parse(String raw, List<Integer> winningNumbers) {
        String trimmed = checkBlank(raw);
        int bonus = parseToInt(trimmed);
        validateRange(bonus);
        validateDuplicate(bonus, winningNumbers);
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

    private static void validateRange(int bonus) {
        if (bonus < 1 || bonus > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private static void validateDuplicate(int bonus, List<Integer> winningNumbers) {
        if (winningNumbers.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}
