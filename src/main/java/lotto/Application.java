package lotto;

import java.util.List;
import lotto.model.Money;
import lotto.service.LottoFactory;
import lotto.support.BonusNumberParser;
import lotto.support.MoneyParser;
import lotto.support.WinningNumbersParser;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        Money money = null;
        while (money == null) {
            String purchaseAmount = inputView.readPurchaseAmount();
            money = MoneyParser.parse(purchaseAmount);
        }

        int count = money.ticketCount();
        LottoFactory lottoFactory = new LottoFactory();
        List<Lotto> lottos = lottoFactory.createLottos(count);

        outputView.printPurchaseCount(count);
        outputView.printLottos(lottos);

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
