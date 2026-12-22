package cl.ufro.isoft.parking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class PenaltyCalculatorTest {
    @Test
    void testCalculate() {
        PenaltyCalculator calculator = new PenaltyCalculator();
        int penalty = calculator.calculate(10, false, false);
        assertEquals(5000, penalty);
    }

    @Test
    void testCalculate2() {
        PenaltyCalculator calculator = new PenaltyCalculator();
        int penalty = calculator.calculate(30, false, true);
        assertEquals(15000, penalty);
    }

    @Test
    void testCalculate3() {
        PenaltyCalculator calculator = new PenaltyCalculator();
        int penalty = calculator.calculate(20, false, true);
        assertEquals(15000, penalty);
    }

    @Test
    void testCalculate5() {
        PenaltyCalculator calculator = new PenaltyCalculator();
        int penalty = calculator.calculate(20, false, false);
        assertEquals(5000, penalty);
    }

}
