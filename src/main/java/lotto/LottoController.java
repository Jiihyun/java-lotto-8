package lotto;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.LottoGenerator;
import lotto.domain.LottoMachine;
import lotto.domain.LottoStore;
import lotto.domain.Lottos;
import lotto.dto.LottoResult;
import lotto.dto.PurchasedLottoResult;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    public void run() {
        int purchasedAmount = InputView.readPurchaseAmount();
        LottoStore lottoStore = new LottoStore(new LottoGenerator());
        Lottos lottos = lottoStore.sell(purchasedAmount);
        List<LottoResult> lottoResults = new ArrayList<>();
        for (Lotto lotto : lottos.getLottos()) {
            lottoResults.add(LottoResult.from(lotto));
        }
        PurchasedLottoResult purchasedLottoResult = new PurchasedLottoResult(lottoResults);
        int purchasedQuantity = lottos.getPurchasedQuantity();
        OutputView.showPurchasedLottos(purchasedQuantity, purchasedLottoResult);

        List<Integer> winningNumbers = InputView.readWinningNumbers();
        Lotto winningLotto = new Lotto(winningNumbers);
        int bonusNumber = InputView.readBonusNumber();
        LottoMachine lottoMachine = new LottoMachine(winningLotto, bonusNumber);
    }
}
