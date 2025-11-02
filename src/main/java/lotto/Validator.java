package lotto;

public class Validator {
    public static int validatePrice(String inputMoney) {
        int price = validateIsNumber(inputMoney); // 숫자인지 검증
        validateThousandUnit(price);              // 1,000원 단위 검증
        validateMinimumPrice(price);              // 1,000원 이상 검증
        return price;
    }

    private static int validateIsNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }

    private static void validateThousandUnit(int price) {
        if (price % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위로 입력해야 합니다.");
        }
    }

    private static void validateMinimumPrice(int price) {
        if (price < 1000) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 이상이어야 합니다.");
        }
    }
}
