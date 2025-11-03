package lotto;

import java.util.HashMap;
import java.util.List;
import lotto.model.Lotto;
import lotto.model.Money;
import lotto.model.RankType;
import lotto.parser.BonusNumberParser;
import lotto.parser.MoneyParser;
import lotto.parser.WinningNumbersParser;
import lotto.service.LottoFactory;
import lotto.service.LottoMatcher;
import lotto.service.ProfitCalculator;
import lotto.service.RankResolver;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        Money money = null;
        while (money == null) {
            try {
                String purchaseAmount = inputView.readPurchaseAmount();
                money = MoneyParser.parse(purchaseAmount);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        int count = money.ticketCount();
        LottoFactory lottoFactory = new LottoFactory();
        List<Lotto> lottos = lottoFactory.createLottos(count);

        outputView.printPurchaseCount(count);
        outputView.printLottos(lottos);

        List<Integer> winningNumbers = null;
        while (winningNumbers == null) {
            try {
                String rawWinningNumbers = inputView.readWinningNumbers();
                winningNumbers = WinningNumbersParser.parse(rawWinningNumbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        Integer bonusNumber = null;
        while (bonusNumber == null) {
            try {
                String rawBonus = inputView.readBonusNumber();
                bonusNumber = BonusNumberParser.parse(rawBonus, winningNumbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        HashMap<RankType, Integer> result = new HashMap<>();
        for (Lotto lotto : lottos) {
            int matchCount = LottoMatcher.countMatches(lotto, winningNumbers);
            boolean bonusMatch = LottoMatcher.isBonusMatch(lotto, bonusNumber);
            RankType rank = RankResolver.resolve(matchCount, bonusMatch);

            result.put(rank, result.getOrDefault(rank, 0) + 1);
        }

        outputView.printResult(result);

        double profitRate = ProfitCalculator.calculateProfitRate(result, money.getAmount());
        outputView.printProfitRate(profitRate);
    }
}
