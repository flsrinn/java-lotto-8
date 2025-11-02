package lotto.support;

import java.util.List;

public class BonusNumberParser {

    public static int parse(String raw, List<Integer> winningNumbers) {
        String trimmed = checkBlank(raw);
        int bonus = Integer.parseInt(trimmed);
        return bonus;
    }

    private static String checkBlank(String raw) {
        if (raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호를 입력해 주세요.");
        }
        return raw.trim();
    }
}
