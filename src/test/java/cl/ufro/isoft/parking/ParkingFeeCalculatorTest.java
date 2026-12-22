package cl.ufro.isoft.parking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class ParkingFeeCalculatorTest {
    @Test
    void testCalculate() {
            ParkingFeeCalculator calculator = new ParkingFeeCalculator();
            int fee = calculator.calculate(90, "CAR", false);
            assertEquals(2400, fee);

    }

    @Test
    void testCalculateMotorcycle() {
        ParkingFeeCalculator calculator = new ParkingFeeCalculator();
        int fee = calculator.calculate(120, "MOTORCYCLE", false);
        assertEquals(1200, fee);
    }

    @Test
    void testCalculatePickup() {
        ParkingFeeCalculator calculator = new ParkingFeeCalculator();
        int fee = calculator.calculate(120, "PICKUP", false);
        assertEquals(3000, fee);
    }

    @Test
    void testCalculatePickupWeekend() {
        ParkingFeeCalculator calculator = new ParkingFeeCalculator();
        int fee = calculator.calculate(120, "PICKUP", true);
        assertEquals(3600, fee);
    }


    @Test
    void testCalculateWeekend(){
        ParkingFeeCalculator calculator = new ParkingFeeCalculator();
        int fee = calculator.calculate(14, "CAR", false);
        assertEquals(0, fee);
    }

    @Test 
    void testCalculateDailyTop(){
        ParkingFeeCalculator calculator = new ParkingFeeCalculator();
        int fee = calculator.calculate(480, "CAR", false);
        assertEquals(9600, fee);
    }
    
    @Test 
    void testCalculateDailyTopPikup(){
        ParkingFeeCalculator calculator = new ParkingFeeCalculator();
        int fee = calculator.calculate(480, "PICKUP", false);
        assertEquals(12000, fee);
    }

    @Test 
    void testCalculateMotorcycleWeekend(){
        ParkingFeeCalculator calculator = new ParkingFeeCalculator();
        int fee = calculator.calculate(90, "MOTORCYCLE", true);
        assertEquals(1440, fee);
    }
     @Test 
    void testCalculatePickupWeekend2(){
        ParkingFeeCalculator calculator = new ParkingFeeCalculator();
        int fee = calculator.calculate(600, "PICKUP", false);
        assertEquals(15000, fee);
    }

}
