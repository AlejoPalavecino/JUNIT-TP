package ejercicio2;

/**
 * Clase que convierte temperaturas entre Celsius y Fahrenheit
 */
public class ConversorTemperatura {

    /**
     * Convierte temperatura de Celsius a Fahrenheit
     * Fórmula: F = (C × 9/5) + 32
     *
     * @param celsius temperatura en grados Celsius
     * @return temperatura en grados Fahrenheit
     */
    public double celsiusAFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    /**
     * Convierte temperatura de Fahrenheit a Celsius
     * Fórmula: C = (F - 32) × 5/9
     *
     * @param fahrenheit temperatura en grados Fahrenheit
     * @return temperatura en grados Celsius
     */
    public double fahrenheitACelsius(double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }
}
