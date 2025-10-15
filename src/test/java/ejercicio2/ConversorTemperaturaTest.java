package ejercicio2;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests para la clase ConversorTemperatura - Ejercicio 2
 * Consigna: Verificar que las conversiones de Celsius a Fahrenheit son correctas
 */
class ConversorTemperaturaTest {

    private ConversorTemperatura conversor;
    private static final double DELTA = 0.01; // Margen de error para comparaciones de doubles

    @BeforeEach
    void setUp() {
        conversor = new ConversorTemperatura();
    }

    @Test
    @DisplayName("Conversión de 0°C a Fahrenheit debe ser 32°F")
    void testCeroCelsiusAFahrenheit() {
        double resultado = conversor.celsiusAFahrenheit(0);
        assertEquals(32.0, resultado, DELTA,
                    "0°C debe ser igual a 32°F (punto de congelación del agua)");
    }

    @Test
    @DisplayName("Conversión de 100°C a Fahrenheit debe ser 212°F")
    void testCienCelsiusAFahrenheit() {
        double resultado = conversor.celsiusAFahrenheit(100);
        assertEquals(212.0, resultado, DELTA,
                    "100°C debe ser igual a 212°F (punto de ebullición del agua)");
    }

    @Test
    @DisplayName("Conversión de 32°F a Celsius debe ser 0°C")
    void testTreintaYDosFahrenheitACelsius() {
        double resultado = conversor.fahrenheitACelsius(32);
        assertEquals(0.0, resultado, DELTA,
                    "32°F debe ser igual a 0°C");
    }

    @Test
    @DisplayName("TEST QUE FALLA - Verifica que los tests detectan errores")
    void testQueFallaIntencionalmente() {
        // Este test falla intencionalmente para demostrar que los tests funcionan
        double resultado = conversor.celsiusAFahrenheit(25);
        assertEquals(100.0, resultado, DELTA,
                    "Este test debe fallar: esperamos 100°F pero 25°C = 77°F");
    }
}
