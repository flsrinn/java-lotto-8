package lotto;

import lotto.model.Money;
import lotto.support.MoneyParser;
import lotto.support.WinningNumbersParser;
import lotto.view.InputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        MoneyParser moneyParser = new MoneyParser();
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
    }
}
