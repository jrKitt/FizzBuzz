import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Dummy {

    @Test
    @DisplayName("Dummy Test")
    public void test() {
        assertEquals(2, 1 + 1);
    }
}
