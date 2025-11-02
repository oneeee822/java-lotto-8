package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // 로또 구매 단위 테스트
    @Test
    @DisplayName("구입 금액만큼 로또를 발행한다")
    void purchaseLottoCountTest() {
        // given
        LottoMachine lottoMachine = new LottoMachine();
        int purchasePrice = 6000;

        // when
        List<Lotto> purchasedLottos = lottoMachine.purchaseLotto(purchasePrice);

        // then
        assertThat(purchasedLottos.size()).isEqualTo(6);
    }

    @Test
    @DisplayName("로또 번호의 개수가 6개가 아니면 IllegalArgumentException을 발생시킨다.")
    void createLottoByInvalidSize() {
        // 7개일 때
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 6개여야 합니다.");

        // 5개일 때
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 6개여야 합니다.");
    }
}
