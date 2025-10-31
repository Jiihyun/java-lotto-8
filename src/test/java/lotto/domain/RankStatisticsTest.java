package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.EnumMap;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RankStatisticsTest {

    private RankStatistics rankStatistics;

    @BeforeEach
    void setUp() {
        rankStatistics = new RankStatistics(initStatistics());
    }

    @Test
    void test() {
        // given
        int purchasedAmount = 50_000;
        // when
        double profit = rankStatistics.calculateProfitRate(purchasedAmount);
        // then
        assertThat(profit).isEqualTo(3010.0);
    }

    private Map<Rank, Integer> initStatistics() {
        Map<Rank, Integer> statistics = new EnumMap<>(Rank.class);
        statistics.put(Rank.FIFTH, 1);
        statistics.put(Rank.THIRD, 1);
        return statistics;
    }
}
