package lotto;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public static int inputPurchasePrice() {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String input = Console.readLine();

                return Validator.validatePrice(input);

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
