package lotto.view;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class DisplayRankTest {

    @Test
    void 보너스_볼_일치를_포함하는_포맷을_표시한다() {
        // given
        int matchingCount = 0;
        // when
        String format = DisplayRank.SECOND.formatLine(matchingCount);
        // then
        assertThat(format).isEqualTo("5개 일치, 보너스 볼 일치 (30,000,000원) - 0개");
    }

    @Test
    void 보너스_볼_일치를_포함하지_않는_포맷을_표시한다() {
        // given
        int matchingCount = 0;
        // when
        String format = DisplayRank.FOURTH.formatLine(matchingCount);
        // then
        assertThat(format).isEqualTo("4개 일치 (50,000원) - 0개");
    }
}
