package lotto;

import lotto.model.Money;
import lotto.view.InputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        String purchaseAmount = inputView.readPurchaseAmount();

        int amount = Integer.parseInt(purchaseAmount);
        Money money = new Money(amount);
    }
}
