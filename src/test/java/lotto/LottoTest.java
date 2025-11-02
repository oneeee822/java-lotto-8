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


    // --- 당첨 번호 테스트 ---

    @Test
    @DisplayName("[예외] 당첨 번호에 숫자가 아닌 값이 포함되면 예외가 발생한다")
    void winningNumbersWithNonNumeric() {
        assertThatThrownBy(() -> Validator.validateNumbers("1,2,3,a,5,6"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 숫자여야 합니다.");
    }

    @Test
    @DisplayName("[예외] 당첨 번호가 6개가 아니면 예외가 발생한다")
    void winningNumbersInvalidSize() {
        assertThatThrownBy(() -> Validator.validateNumbers("1,2,3,4,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 6개여야 합니다.");
    }

    @Test
    @DisplayName("[예외] 당첨 번호에 중복이 있으면 예외가 발생한다")
    void winningNumbersWithDuplicates() {
        assertThatThrownBy(() -> Validator.validateNumbers("1,2,3,4,5,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 중복될 수 없습니다.");
    }

    @Test
    @DisplayName("[예외] 당첨 번호가 1~45 범위를 벗어나면 예외가 발생한다")
    void winningNumbersOutOfRange() {
        assertThatThrownBy(() -> Validator.validateNumbers("1,2,3,4,5,46"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }


    // --- 보너스 번호 테스트 ---

    @Test
    @DisplayName("올바른 보너스 번호는 int를 반환한다")
    void validBonusNumber() {
        assertThat(Validator.validateNumber("45")).isEqualTo(45);
        assertThat(Validator.validateNumber("1")).isEqualTo(1);
    }

    @Test
    @DisplayName("[예외] 보너스 번호가 1 미만이면 예외가 발생한다")
    void bonusNumberOutOfRangeLow() {
        assertThatThrownBy(() -> Validator.validateNumber("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @Test
    @DisplayName("[예외] 보너스 번호가 45 초과면 예외가 발생한다")
    void bonusNumberOutOfRangeHigh() {
        assertThatThrownBy(() -> Validator.validateNumber("46"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @Test
    @DisplayName("[예외] 보너스 번호가 숫자가 아니면 예외가 발생한다")
    void bonusNumberNonNumeric() {
        assertThatThrownBy(() -> Validator.validateNumber("a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호는 숫자여야 합니다.");
    }
}
