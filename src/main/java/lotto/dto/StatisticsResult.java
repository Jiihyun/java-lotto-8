package lotto.dto;

import java.util.Map;
import lotto.domain.Rank;
import lotto.domain.RankStatistics;

public record StatisticsResult(
        int matchingCountOfFifth,
        int matchingCountOfFourth,
        int matchingCountOfThird,
        int matchingCountOfSecond,
        int matchingCountOfFirst,
        double profit
) {
    public static StatisticsResult from(RankStatistics rankStatistics, double profit) {
        Map<Rank, Integer> statistics = rankStatistics.getStatistics();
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
