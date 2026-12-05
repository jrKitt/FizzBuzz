import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzTest {

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resource/FizzBuzzTestSeed.csv")
    @DisplayName("FizzBuzz Test")
    public void test(int number, String expect) {
        assertEquals(expect,FizzBuzz.check(number));
    }

}
