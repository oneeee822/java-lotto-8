package lotto;

import java.util.List;

public class OutputView {
    public static void outputPurchaseLotto(List<Lotto> lottoList) {
        System.out.println("\n"+lottoList.size()+"개를 구매했습니다.");

        for(Lotto l : lottoList){
            System.out.println(l.toString());
        }
    }
}
