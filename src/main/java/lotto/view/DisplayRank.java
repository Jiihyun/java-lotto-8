package lotto.view;

import java.util.List;
import lotto.domain.Rank;

public enum DisplayRank {

    FIRST(Rank.FIRST),
    SECOND(Rank.SECOND),
    THIRD(Rank.THIRD),
    FOURTH(Rank.FOURTH),
    FIFTH(Rank.FIFTH),
    ;

    private final Rank rank;

    DisplayRank(Rank rank) {
        this.rank = rank;
    }

    public static List<DisplayRank> ordered() {
        return List.of(FIFTH, FOURTH, THIRD, SECOND, FIRST);
    }

    public String formatLine(int count) {
        String text = "%d개 일치".formatted(rank.getMatchingCount());
        if (rank.requiresBonusNumber()) {
            text += ", 보너스 볼 일치";
        }
        return "%s (%,d원) - %d개".formatted(text, rank.getPrizeAmount(), count);
    }

    public Rank rank() {
        return rank;
    }
}
