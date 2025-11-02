package lotto.support;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class WinningNumbersParserTest {
    @Test
    void 빈_문자열_예외_테스트() {
        String input = "  ";

        assertThatThrownBy(() -> WinningNumbersParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("구입 금액을 입력해 주세요");
    }

    @Test
    void 숫자_개수_예외_테스트() {
        String input = "1,2,3,4,5";

        assertThatThrownBy(() -> WinningNumbersParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("6개의 숫자여야 합니다");
    }

    @Test
    void 숫자_아닌_값_예외_테스트() {
        String input = "1,2,3,4,5,a";

        assertThatThrownBy(() -> WinningNumbersParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자만 입력 가능합니다");
    }

    @Test
    void 숫자_범위_예외_테스트() {
        String input = "1,2,3,4,5,46";

        assertThatThrownBy(() -> WinningNumbersParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45 사이의 숫자여야 합니다");
    }
}
