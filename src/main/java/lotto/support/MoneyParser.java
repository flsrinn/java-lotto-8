package lotto.support;

import lotto.model.Money;

public class MoneyParser {
    public static Money parse(String raw) {
        String trimmed = checkBlank(raw);
        checkDigits(trimmed);
        int value = parseToInt(trimmed);
        return new Money(value);
    }

    private static String checkBlank(String raw) {
        if(raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 구입 금액을 입력해 주세요.");
        }
        return raw.trim();
    }

    private static void checkDigits(String input) {
        for (int i=0; i<input.length(); i++) {
            char c = input.charAt(i);
            if(!Character.isDigit(c)) {
                throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자만 입력 가능합니다.");
            }
        }
    }

    private static int parseToInt(String input) {
        try {
            return Integer.parseInt(input);
        } catch(NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 정수만 입력 가능합니다.");
        }
    }
}
