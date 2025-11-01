package lotto;

import lotto.model.Money;
import lotto.support.MoneyParser;
import lotto.view.InputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        MoneyParser moneyParser = new MoneyParser();
        Money money = null;

        while (money == null) {
            String purchaseAmount = inputView.readPurchaseAmount();
            money = MoneyParser.parse(purchaseAmount);
        }

        String winningNumbers = inputView.readWinningNumbers();
    }
}
