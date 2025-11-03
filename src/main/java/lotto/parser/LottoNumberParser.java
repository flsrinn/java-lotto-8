package lotto.parser;

import java.util.List;
import lotto.util.InputValidator;

public class LottoNumberParser {
    public static void validateLottoNumbers(List<Integer> numbers) {
        InputValidator.validateDuplicate(numbers, "로또 번호는 중복될 수 없습니다.");
    }
}
