package lotto.domain;

import java.util.Map;

public class ProfitCalculator {

    private static final int PERCENTAGE_MULTIPLIER = 100;

    public double calculate(Map<Rank, Integer> statistics, int purchasedAmount) {
        double totalPrizeAmount = 0;
        for (Map.Entry<Rank, Integer> entry : statistics.entrySet()) {
            totalPrizeAmount += (entry.getKey().getPrizeAmount() * entry.getValue());
        }
        return (totalPrizeAmount / purchasedAmount) * PERCENTAGE_MULTIPLIER;
    }
}
