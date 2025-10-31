package lotto.view;

import lotto.dto.PurchasedLottoResult;
import lotto.dto.StatisticsResult;

public final class OutputView {

    private static final String ERROR_MESSAGE_PREFIX = "[ERROR]";
    private static final String NEW_LINE = System.lineSeparator();
    private static final String STATISTIC_FORMAT = """
            
            당첨 통계
            ---
            3개 일치 (5,000원) - %d개
            4개 일치 (50,000원) - %d개
            5개 일치 (1,500,000원) - %d개
            5개 일치, 보너스 볼 일치 (30,000,000원) - %d개
            6개 일치 (2,000,000,000원) - %d개
            총 수익률은 %,.1f%%입니다.
            """;

    private OutputView() {
    }

    public static void showPurchasedLottos(int lottoQuantity, PurchasedLottoResult purchasedLottoResult) {
        System.out.println(NEW_LINE + lottoQuantity + "개를 구매했습니다.");
        purchasedLottoResult.purchasedLottos()
                .forEach(lottoResult -> System.out.println(lottoResult.numbers()));
    }

    public static void showStatistics(StatisticsResult statisticsResult) {
        System.out.println(
                STATISTIC_FORMAT.formatted(
                        statisticsResult.matchingCountOfFifth(),
                        statisticsResult.matchingCountOfFourth(),
                        statisticsResult.matchingCountOfThird(),
                        statisticsResult.matchingCountOfSecond(),
                        statisticsResult.matchingCountOfFirst(),
                        statisticsResult.profit()
                ));
    }

    public static void printError(String message) {
        System.out.println(ERROR_MESSAGE_PREFIX + message);
    }
}
