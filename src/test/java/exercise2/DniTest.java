package exercise2;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

public class DniTest {

    @ParameterizedTest
    @CsvSource({
            "12345678, Z",
            "00000000, T",
            "11111111, H",
            "22222222, J",
            "33333333, P",
            "44444444, A",
            "55555555, K",
            "66666666, Q",
            "77777777, B",
            "88888888, Y",
            "99999999, R"
    })
    public void testDniLetter(int number, char letter) {

        DniCalculation dni = new DniCalculation();

        assertThat(dni.calculateLetter(number)).isEqualTo(letter);

    }

    @Test
    public void testNegativeNumber() {
        DniCalculation dni = new DniCalculation();
        boolean error = false;
        try {
            dni.calculateLetter(-1);
        } catch (IllegalArgumentException e) {
            error = true;
        }
        assertThat(error).isTrue();
    }

    @Test
    public void testTooBigNumber() {
        DniCalculation dni = new DniCalculation();
        boolean error = false;
        try {
            dni.calculateLetter(100000000);
        } catch (IllegalArgumentException e) {
            error = true;
        }
        assertThat(error).isTrue();
    }
}