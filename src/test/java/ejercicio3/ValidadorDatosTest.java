package ejercicio3;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests para la clase ValidadorDatos - Ejercicio 3
 * Consigna: Validar que un método lanza una excepción si se le pasa un valor nulo
 */
class ValidadorDatosTest {

    private ValidadorDatos validador;

    @BeforeEach
    void setUp() {
        validador = new ValidadorDatos();
    }

    @Test
    @DisplayName("procesarNombre lanza IllegalArgumentException cuando el nombre es nulo")
    void testProcesarNombreConNulo() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            validador.procesarNombre(null);
        }, "Debe lanzar IllegalArgumentException cuando el nombre es nulo");

        assertEquals("El nombre no puede ser nulo", exception.getMessage(),
                    "El mensaje de la excepción debe ser correcto");
    }

    @Test
    @DisplayName("calcularLongitud lanza NullPointerException cuando el texto es nulo")
    void testCalcularLongitudConNulo() {
        NullPointerException exception = assertThrows(NullPointerException.class, () -> {
            validador.calcularLongitud(null);
        }, "Debe lanzar NullPointerException cuando el texto es nulo");

        assertEquals("El texto no puede ser nulo", exception.getMessage(),
                    "El mensaje de la excepción debe ser correcto");
    }

    @Test
    @DisplayName("concatenar lanza IllegalArgumentException cuando algún parámetro es nulo")
    void testConcatenarConParametroNulo() {
        // Verifica que lanza excepción cuando el primer parámetro es nulo
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            validador.concatenar(null, "mundo");
        }, "Debe lanzar IllegalArgumentException cuando str1 es nulo");

        assertEquals("Los parámetros no pueden ser nulos", exception.getMessage(),
                    "El mensaje de la excepción debe ser correcto");
    }

    @Test
    @DisplayName("TEST QUE FALLA - Verifica que los tests detectan errores")
    void testQueFallaIntencionalmente() {
        // Este test falla intencionalmente para demostrar que los tests funcionan
        String resultado = validador.procesarNombre("Juan");
        assertEquals("Adiós, Juan", resultado,
                    "Este test debe fallar: esperamos 'Adiós' pero el método retorna 'Hola'");
    }
}
