package lotto;

import java.util.List;

public class Controller {

    public void run() {

        LottoMachine lottoMachine = new LottoMachine();

        int money = InputView.inputPurchasePrice();
        List<Lotto> lottoList = lottoMachine.purchaseLotto(money);
        OutputView.outputPurchaseLotto(lottoList);

        List<Integer> lotto = InputView.inputLottoNumbers();
        Integer bonusNum = InputView.inputBonusNumber();

    }


}
