package lotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import camp.nextstep.edu.missionutils.Randoms;

public class LottoMachine {

    public List<Lotto> purchaseLotto(int purchasePrice){
        int tryCnt = purchasePrice/1000;

        List<Lotto> lottoList = new ArrayList<>();
        for(int i=0; i<tryCnt; i++){
            lottoList.add(buyLotto());
        }

        return lottoList;
    }

    private Lotto buyLotto() {
        List<Integer> num = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        Collections.sort(num);

        return new Lotto(num);
    }
}
