package lotto.view;

import lotto.dto.PurchasedLottoResult;

public final class OutputView {

    private static final String NEW_LINE = System.lineSeparator();

    private OutputView() {
    }

    public static void showPurchasedLottos(int lottoQuantity, PurchasedLottoResult purchasedLottoResult) {
        System.out.println(NEW_LINE + lottoQuantity + "개를 구매했습니다.");
        purchasedLottoResult.purchasedLottos()
                .forEach(lottoResult -> System.out.println(lottoResult.numbers()));
    }
}
