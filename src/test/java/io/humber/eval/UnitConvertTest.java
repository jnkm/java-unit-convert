package io.humber.eval;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UnitConvertTest {

    private static final double DELTA = 1e-6;

    @Test
    void temperature_celsiusToFahrenheit() {
        assertEquals(32.0, UnitConvert.celsiusToFahrenheit(0.0), DELTA);
        assertEquals(212.0, UnitConvert.celsiusToFahrenheit(100.0), DELTA);
        assertEquals(-40.0, UnitConvert.celsiusToFahrenheit(-40.0), DELTA);
    }

    @Test
    void temperature_fahrenheitToCelsius() {
        assertEquals(0.0, UnitConvert.fahrenheitToCelsius(32.0), DELTA);
        assertEquals(100.0, UnitConvert.fahrenheitToCelsius(212.0), DELTA);
    }

    @Test
    void temperature_celsiusKelvinRoundTrip() {
        double c = 25.0;
        assertEquals(c, UnitConvert.kelvinToCelsius(UnitConvert.celsiusToKelvin(c)), DELTA);
    }

    @Test
    void distance_kmMilesRoundTrip() {
        double km = 100.0;
        assertEquals(km, UnitConvert.milesToKilometers(UnitConvert.kilometersToMiles(km)), DELTA);
    }

    @Test
    void distance_inchCmRoundTrip() {
        double inches = 12.0;
        assertEquals(inches, UnitConvert.centimetersToInches(UnitConvert.inchesToCentimeters(inches)), DELTA);
    }

    @Test
    void mass_kgLbRoundTrip() {
        double kg = 70.0;
        assertEquals(kg, UnitConvert.poundsToKilograms(UnitConvert.kilogramsToPounds(kg)), DELTA);
    }
}
