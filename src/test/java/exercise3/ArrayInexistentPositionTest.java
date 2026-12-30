package exercise3;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ArrayInexistentPositionTest {

    @Test
    public void testInexistentPosition() {
        ArrayInexistentPosition array = new ArrayInexistentPosition();
        boolean error = false;
        try {
            array.accesInexistentPosition();
        } catch (ArrayIndexOutOfBoundsException e) {
            error = true;
        }
        assertThat(error).isTrue();
    }
}