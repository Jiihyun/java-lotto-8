package lotto.util;

import lotto.exception.ExceptionMessage;

public final class Parser {

    private Parser() {
    }

    public static int parseToInt(String number) {
        try {
            return Integer.parseInt(number);
        } catch (NumberFormatException numberFormatException) {
            throw new IllegalArgumentException(ExceptionMessage.NOT_NUMBER.getMessage());
        }
    }
}
