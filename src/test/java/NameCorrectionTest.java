import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class NameCorrectionTest
{
    @Test
    void testSoftsolFormat()
    {
        assertEquals(
            "CAF SoftSol India Pvt Ltd.",
            NameCorrection.normalizeCompanyName("CAF softsol")
        );
    }
    @Test
    void testSolutionFormat() {
        assertEquals(
            "CAF SoftSol India Pvt Ltd.",
            NameCorrection.normalizeCompanyName("CAF solution")
        );
    }
    @Test
    void testMessyFormat() {
        assertEquals(
            "CAF SoftSol India Pvt Ltd.",
            NameCorrection.normalizeCompanyName(
                "CAF           softSolution  India	Pvt Limited"
            )
        );
    }
    @Test
    void testEmptyString() {
        assertEquals(
            "CAF SoftSol India Pvt Ltd.",
            NameCorrection.normalizeCompanyName("")
        );
    }
    @Test
    void testNullValue() {
        assertEquals(
            "CAF SoftSol India Pvt Ltd.",
            NameCorrection.normalizeCompanyName(null)
        );
    }
}
