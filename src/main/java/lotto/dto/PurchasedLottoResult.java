package lotto.dto;

import java.util.List;
import lotto.domain.Lottos;

public record PurchasedLottoResult(List<LottoResult> purchasedLottos) {

    public static PurchasedLottoResult from(Lottos lottos) {
        List<LottoResult> results = lottos.getLottos().stream()
                .map(LottoResult::from)
                .toList();
        return new PurchasedLottoResult(results);
    }
}
