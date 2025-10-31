package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public String readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        return Console.readLine();
    }

    // TODO: 당첨 번호, 보너스 번호 입력 받기
}
