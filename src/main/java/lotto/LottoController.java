package lotto;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import lotto.domain.LottoGenerator;
import lotto.domain.LottoMachine;
import lotto.domain.LottoStore;
import lotto.domain.Lottos;
import lotto.domain.ProfitCalculator;
import lotto.domain.Rank;
import lotto.dto.PurchasedLottoResult;
import lotto.dto.StatisticsResult;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    public void run() {
        Lottos purchasedLottos = retryOnInvalidInput(this::purchaseLottos);
        LottoMachine lottoMachine = setupLottoMachine();
        Map<Rank, Integer> statistics = lottoMachine.draw(purchasedLottos);
        showStatistics(statistics, purchasedLottos);
    }

    private Lottos purchaseLottos() {
        int purchasedAmount = InputView.readPurchaseAmount();
        LottoStore lottoStore = new LottoStore(new LottoGenerator());
        Lottos purchasedLottos = lottoStore.issueTickets(purchasedAmount);
        showPurchasedLottos(purchasedLottos);
        return purchasedLottos;
    }

    private void showPurchasedLottos(Lottos lottos) {
        int purchasedQuantity = lottos.getPurchasedQuantity();
        PurchasedLottoResult purchasedLottoResult = PurchasedLottoResult.from(lottos);
        OutputView.showPurchasedLottos(purchasedQuantity, purchasedLottoResult);
    }

    private LottoMachine setupLottoMachine() {
        Lotto winningLotto = retryOnInvalidInput(this::readWinningNumbers);
        return retryOnInvalidInput(() -> readBonusNumber(winningLotto));
    }

    private Lotto readWinningNumbers() {
        List<Integer> winningNumbers = InputView.readWinningNumbers();
        return new Lotto(winningNumbers);
    }

    private LottoMachine readBonusNumber(Lotto winningLotto) {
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
