package lotto;

import java.util.List;
import lotto.model.Money;
import lotto.support.BonusNumberParser;
import lotto.support.MoneyParser;
import lotto.support.WinningNumbersParser;
import lotto.view.InputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        Money money = null;

        while (money == null) {
            String purchaseAmount = inputView.readPurchaseAmount();
            money = MoneyParser.parse(purchaseAmount);
        }

        List<Integer> winningNumbers = null;
        while (winningNumbers == null) {
            String rawWinningNumbers = inputView.readWinningNumbers();
            winningNumbers = WinningNumbersParser.parse(rawWinningNumbers);
        }

        Integer bonusNumber = null;
        while (bonusNumber == null) {
            String rawBonus = inputView.readBonusNumber();
            bonusNumber = BonusNumberParser.parse(rawBonus, winningNumbers);
        }
    }
}
