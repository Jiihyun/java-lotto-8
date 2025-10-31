package lotto.exception;


public enum ExceptionMessage {

    BLANK_INPUT("값을 입력하지 않으셨습니다."),
    NOT_NUMBER("정수만 입력 가능합니다."),
    INVALID_LOTTO_SIZE("로또 번호는 6개여야 합니다."),
    NUMBER_OUT_OF_RANGE("로또 번호는 1부터 45 사이여야 합니다."),
    DUPLICATED_LOTTO_NUMBER("로또 번호는 중복될 수 없습니다."),
    WRONG_PURCHASE_AMOUNT_UNIT("1000원 단위로 구매 가능합니다."),
    PURCHASE_AMOUNT_OUT_OF_RANGE("구입 가능 범위를 벗어났습니다."),
    ;

    private final String message;

    ExceptionMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
