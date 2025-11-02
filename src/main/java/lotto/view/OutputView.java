package lotto.view;

import lotto.dto.PurchasedLottoResult;
import lotto.dto.StatisticsResult;

public final class OutputView {

    private static final String ERROR_MESSAGE_PREFIX = "[ERROR] ";
    private static final String NEW_LINE = System.lineSeparator();

    private OutputView() {
    }

    public static void showPurchasedLottos(int lottoQuantity, PurchasedLottoResult purchasedLottoResult) {
        showMessage(NEW_LINE + lottoQuantity + "개를 구매했습니다.");
        purchasedLottoResult.purchasedLottos()
                .forEach(lottoResult -> showMessage(lottoResult.numbers()));
    }

    public static void showStatistics(StatisticsResult statisticsResult) {
        showMessage(NEW_LINE + "당첨 통계" + NEW_LINE + "---");
        for (DisplayRank displayRank : DisplayRank.ordered()) {
            showMessage(displayRank.formatLine(statisticsResult.matchingCounts().get(displayRank.rank())));
        }
        showMessage("총 수익률은 %,.1f%%입니다.".formatted(statisticsResult.profit()));
    }

    public static <T> void showMessage(T message) {
        System.out.println(message);
    }

    public static void showError(String message) {
        showMessage(ERROR_MESSAGE_PREFIX + message);
    }
}
