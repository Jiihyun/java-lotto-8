package lotto.dto;

import java.util.Map;
import lotto.domain.Rank;

public record StatisticsResult(
        int matchingCountOfFifth,
        int matchingCountOfFourth,
        int matchingCountOfThird,
        int matchingCountOfSecond,
        int matchingCountOfFirst,
        double profit
) {
    public static StatisticsResult from(Map<Rank, Integer> statistics, double profit) {
        return new StatisticsResult(
                statistics.get(Rank.FIFTH),
                statistics.get(Rank.FOURTH),
                statistics.get(Rank.THIRD),
                statistics.get(Rank.SECOND),
                statistics.get(Rank.FIRST),
                profit
        );
    }
}
