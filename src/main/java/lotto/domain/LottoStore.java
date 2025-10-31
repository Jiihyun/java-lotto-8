package lotto.domain;

import lotto.exception.ExceptionMessage;

public class LottoStore {

    private static final int LOTTO_PRICE = 1_000;
    private static final int LOTTO_PRICE_MIN_RANGE = 1_000;
    private static final int LOTTO_PRICE_MAX_RANGE = 100_000;

    public void sell(int purchaseAmount) {
        validatePurchaseAmount(purchaseAmount);
    }

    private void validatePurchaseAmount(int purchaseAmount) {
        validateUnit(purchaseAmount);
        validateRange(purchaseAmount);
    }

    private void validateUnit(int purchaseAmount) {
        if (hasRemainder(purchaseAmount)) {
            throw new IllegalArgumentException(ExceptionMessage.WRONG_PURCHASE_AMOUNT_UNIT.getMessage());
        }
    }

    private boolean hasRemainder(int purchaseAmount) {
        return purchaseAmount % LOTTO_PRICE != 0;
    }

    private void validateRange(int purchaseAmount) {
        if (isOutOfRange(purchaseAmount)) {
            throw new IllegalArgumentException(ExceptionMessage.PURCHASE_AMOUNT_OUT_OF_RANGE.getMessage());
        }
    }

    private boolean isOutOfRange(int purchaseAmount) {
        return purchaseAmount < LOTTO_PRICE_MIN_RANGE || purchaseAmount > LOTTO_PRICE_MAX_RANGE;
    }
}
