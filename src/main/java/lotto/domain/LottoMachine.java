package lotto.domain;

import java.util.EnumMap;
import java.util.Map;
import lotto.Lotto;
import lotto.exception.ExceptionMessage;

public class LottoMachine {

    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    private final Lotto winningLotto;
    private final int bonusNumber;

    public LottoMachine(Lotto winningLotto, int bonusNumber) {
        validate(winningLotto, bonusNumber);
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    private void validate(Lotto winningLotto, int bonusNumber) {
        validateBonusNumberRange(bonusNumber);
        validateUniqueNumbers(winningLotto, bonusNumber);
    }

    private void validateBonusNumberRange(int bonusNumber) {
        if (isOutOfRange(bonusNumber)) {
            throw new IllegalArgumentException(ExceptionMessage.NUMBER_OUT_OF_RANGE.getMessage());
        }
    }

    private boolean isOutOfRange(Integer number) {
        return number < MIN_NUMBER || number > MAX_NUMBER;
    }

    private void validateUniqueNumbers(Lotto winningLotto, int bonusNumber) {
        if (winningLotto.contains(bonusNumber)) {
            throw new IllegalArgumentException(ExceptionMessage.DUPLICATED_LOTTO_NUMBER.getMessage());
        }
    }

    public RankStatistics draw(Lottos lottos) {
        Map<Rank, Integer> statistics = initStatistics();
        saveRank(lottos, statistics);
        return new RankStatistics(statistics);
    }

    private Map<Rank, Integer> initStatistics() {
        Map<Rank, Integer> statistics = new EnumMap<>(Rank.class);

        for (Rank rank : Rank.values()) {
            statistics.put(rank, 0);
        }
        return statistics;
    }

    private void saveRank(Lottos lottos, Map<Rank, Integer> statistics) {
        for (Lotto lotto : lottos.getLottos()) {
            int matchingCount = lotto.findMatchingCount(winningLotto);
            boolean hasBonusNumber = lotto.contains(bonusNumber);
            Rank rank = Rank.findRank(matchingCount, hasBonusNumber);
            statistics.put(rank, statistics.getOrDefault(rank, 0) + 1);
        }
    }
}
