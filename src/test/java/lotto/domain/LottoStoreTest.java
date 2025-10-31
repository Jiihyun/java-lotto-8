package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LottoStoreTest {

    private LottoStore lottoStore;

    @BeforeEach
    void setUp() {
        lottoStore = new LottoStore(new LottoGenerator());
    }

    @ParameterizedTest
    @CsvSource(value = {
            "3_000, 3",
            "1_000, 1",
            "100_000, 100"
    })
    void 받은_금액만큼_로또를_판매할_수_있다(int purchasedAmount, int expectedQuantity) {
        // given
        // when
        Lottos lottos = lottoStore.sell(purchasedAmount);
        // then
        assertThat(lottos.getPurchasedQuantity()).isEqualTo(expectedQuantity);
    }

}
