package lotto.domain;

import java.util.Map;

public class RankStatistics {

    private static final int PERCENTAGE_MULTIPLIER = 100;

    private final Map<Rank, Integer> statistics;

    public RankStatistics(Map<Rank, Integer> statistics) {
        this.statistics = statistics;
    }

    public double calculateProfitRate(int purchasedAmount) {
        double totalPrizeAmount = statistics.entrySet().stream()
                .mapToDouble(entry -> (entry.getKey().getPrizeAmount() * entry.getValue()))
                .sum();
        return (totalPrizeAmount / purchasedAmount) * PERCENTAGE_MULTIPLIER;
    }

    public Map<Rank, Integer> getStatistics() {
        return Map.copyOf(statistics);
    }
}
