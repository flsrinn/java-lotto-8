package lotto;

import lotto.model.Money;
import lotto.view.InputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        Money money = null;

        while (money == null) {
            String purchaseAmount = inputView.readPurchaseAmount();
            int amount = Integer.parseInt(purchaseAmount);
            money = new Money(amount);
        }
    }
}
