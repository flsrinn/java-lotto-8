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
}
