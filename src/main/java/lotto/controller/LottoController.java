package lotto.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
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

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoFactory lottoFactory;

    public LottoController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoFactory = new LottoFactory();
    }

    public void run() {
        Money money = requestMoney();
        List<Lotto> lottos = purchaseLottos(money);

        outputView.printPurchaseCount(money.ticketCount());
        outputView.printLottos(lottos);

        List<Integer> winningNumbers = requestWinningNumbers();
        int bonusNumber = requestBonusNumber(winningNumbers);

        Map<RankType, Integer> result = evaluate(lottos, winningNumbers, bonusNumber);
        outputView.printResult(new HashMap<>(result));

        double profitRate = ProfitCalculator.calculateProfitRate(result, money.getAmount());
        outputView.printProfitRate(profitRate);
    }

    private Money requestMoney() {
        while (true) {
            try {
                String purchaseAmount = inputView.readPurchaseAmount();
                return MoneyParser.parse(purchaseAmount);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private List<Lotto> purchaseLottos(Money money) {
        int count = money.ticketCount();
        return lottoFactory.createLottos(count);
    }

    private List<Integer> requestWinningNumbers() {
        while (true) {
            try {
                String rawWinningNumbers = inputView.readWinningNumbers();
                return WinningNumbersParser.parse(rawWinningNumbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int requestBonusNumber(List<Integer> winningNumbers) {
        while (true) {
            try {
                String rawBonus = inputView.readBonusNumber();
                return BonusNumberParser.parse(rawBonus, winningNumbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private Map<RankType, Integer> evaluate(List<Lotto> lottos, List<Integer> winningNumbers, int bonusNumber) {
        Map<RankType, Integer> result = new HashMap<>();
        for (Lotto lotto : lottos) {
            int match = LottoMatcher.countMatches(lotto, winningNumbers);
            boolean bonusMatch = LottoMatcher.isBonusMatch(lotto, bonusNumber);
            RankType rank = RankResolver.resolve(match, bonusMatch);
            result.put(rank, result.getOrDefault(rank, 0) + 1);
        }
        return result;
    }
}