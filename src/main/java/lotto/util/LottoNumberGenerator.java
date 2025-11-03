package lotto.util;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lotto.parser.LottoNumberParser;

public class LottoNumberGenerator {
    public static List<Integer> generate() {
        List<Integer> numbers = new ArrayList<>(Randoms.pickUniqueNumbersInRange(1, 45, 6));
        LottoNumberParser.validateLottoNumbers(numbers);
        Collections.sort(numbers);
        return numbers;
    }
}
