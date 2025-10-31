package lotto;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import lotto.domain.LottoGenerator;
import lotto.domain.LottoMachine;
import lotto.domain.LottoStore;
import lotto.domain.Lottos;
import lotto.domain.ProfitCalculator;
import lotto.domain.Rank;
import lotto.dto.LottoResult;
import lotto.dto.PurchasedLottoResult;
import lotto.dto.StatisticsResult;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    public void run() {
        Lottos lottos = retryOnInvalidInput(LottoController::purchaseLottos);
        showPurchasedLottos(lottos);

        Lotto winningLotto = retryOnInvalidInput(LottoController::readWinningNumbers);
        LottoMachine lottoMachine = retryOnInvalidInput(() -> readBonusNumber(winningLotto));

        Map<Rank, Integer> statistics = lottoMachine.draw(lottos);
        showStatistics(statistics, lottos);
    }

    private static Lottos purchaseLottos() {
        int purchasedAmount = InputView.readPurchaseAmount();
        LottoStore lottoStore = new LottoStore(new LottoGenerator());
        return lottoStore.sell(purchasedAmount);
    }

    private void showPurchasedLottos(Lottos lottos) {
        List<LottoResult> lottoResults = new ArrayList<>();
        for (Lotto lotto : lottos.getLottos()) {
            lottoResults.add(LottoResult.from(lotto));
        }
        PurchasedLottoResult purchasedLottoResult = new PurchasedLottoResult(lottoResults);
        int purchasedQuantity = lottos.getPurchasedQuantity();
        OutputView.showPurchasedLottos(purchasedQuantity, purchasedLottoResult);
    }

    private static Lotto readWinningNumbers() {
        List<Integer> winningNumbers = InputView.readWinningNumbers();
        return new Lotto(winningNumbers);
    }

    private static LottoMachine readBonusNumber(Lotto winningLotto) {
        int bonusNumber = InputView.readBonusNumber();
        return new LottoMachine(winningLotto, bonusNumber);
    }

    private void showStatistics(Map<Rank, Integer> statistics, Lottos lottos) {
        ProfitCalculator profitCalculator = new ProfitCalculator();
        double profit = profitCalculator.calculate(statistics, lottos.getPurchasedQuantity() * 1000);
        StatisticsResult statisticsResult = StatisticsResult.from(statistics, profit);
        OutputView.showStatistics(statisticsResult);
    }

    private <T> T retryOnInvalidInput(Supplier<T> input) {
        while (true) {
            try {
                return input.get();
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }
}
