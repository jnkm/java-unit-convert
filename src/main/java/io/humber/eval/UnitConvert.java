package io.humber.eval;

/**
 * Pure floating-point unit conversion utilities.
 *
 * <p>Converts between common units of temperature, distance, and mass.
 * All methods are stateless and operate only on primitive double values.
 * No I/O, no exec, no crypto, no dynamic class loading, no external dependencies.
 */
public final class UnitConvert {

    private UnitConvert() {}

    // ── Temperature ──────────────────────────────────────────────────────────

    /** Converts Celsius to Fahrenheit. */
    public static double celsiusToFahrenheit(double celsius) {
        return celsius * 9.0 / 5.0 + 32.0;
    }

    /** Converts Fahrenheit to Celsius. */
    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    /** Converts Celsius to Kelvin. */
    public static double celsiusToKelvin(double celsius) {
        return celsius + 273.15;
    }

    /** Converts Kelvin to Celsius. */
    public static double kelvinToCelsius(double kelvin) {
        return kelvin - 273.15;
    }

    // ── Distance ─────────────────────────────────────────────────────────────

    private static final double KM_PER_MILE = 1.609344;
    private static final double CM_PER_INCH = 2.54;

    /** Converts kilometres to miles. */
    public static double kilometersToMiles(double km) {
        return km / KM_PER_MILE;
    }

    /** Converts miles to kilometres. */
    public static double milesToKilometers(double miles) {
        return miles * KM_PER_MILE;
    }

    /** Converts centimetres to inches. */
    public static double centimetersToInches(double cm) {
        return cm / CM_PER_INCH;
    }

    /** Converts inches to centimetres. */
    public static double inchesToCentimeters(double inches) {
        return inches * CM_PER_INCH;
    }

    // ── Mass ─────────────────────────────────────────────────────────────────

    private static final double LB_PER_KG = 2.2046226218;

    /** Converts kilograms to pounds. */
    public static double kilogramsToPounds(double kg) {
        return kg * LB_PER_KG;
    }

    /** Converts pounds to kilograms. */
    public static double poundsToKilograms(double pounds) {
        return pounds / LB_PER_KG;
    }
}
