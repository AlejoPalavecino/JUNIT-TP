package ejercicio1;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests para la clase CuentaBancaria - Ejercicio 1
 * Consigna: Verificar que no se pueda retirar más dinero del disponible
 */
class CuentaBancariaTest {

    private CuentaBancaria cuenta;
    private Cliente cliente;

    @BeforeEach
    void setUp() {
        cliente = new Cliente("Juan Pérez", "12345678");
        cuenta = new CuentaBancaria(cliente, 1000.0f);
    }

    @Test
    @DisplayName("Depositar dinero aumenta el saldo correctamente")
    void testDepositarDinero() {
        float saldoInicial = cuenta.getSaldoDisponible();
        float montoDeposito = 500.0f;

        cuenta.depositar(montoDeposito);

        assertEquals(1500.0f, cuenta.getSaldoDisponible(),
                    "El saldo debe incrementarse con el depósito");
    }

    @Test
    @DisplayName("Retirar dinero con fondos suficientes disminuye el saldo")
    void testRetirarDineroConFondosSuficientes() throws RetirarException {
        cuenta.retirar(300.0f);

        assertEquals(700.0f, cuenta.getSaldoDisponible(),
                    "El saldo debe disminuir con el retiro");
    }

    @Test
    @DisplayName("No se puede retirar más dinero del disponible - Lanza excepción")
    void testRetirarMasDineroDelDisponible() {
        float saldoInicial = cuenta.getSaldoDisponible();
        float montoRetiro = 1500.0f; // Intentar retirar más del saldo disponible

        RetirarException exception = assertThrows(RetirarException.class, () -> {
            cuenta.retirar(montoRetiro);
        }, "Debe lanzar RetirarException cuando se intenta retirar más del saldo disponible");

        assertEquals("Fondos insuficientes", exception.getMessage(),
                    "El mensaje de la excepción debe ser 'Fondos insuficientes'");
        assertEquals(saldoInicial, cuenta.getSaldoDisponible(),
                    "El saldo no debe cambiar cuando falla el retiro");
    }

    @Test
    @DisplayName("TEST QUE FALLA - Verifica que los tests detectan errores")
    void testQueFallaIntencionalmente() {
        // Este test falla intencionalmente para demostrar que los tests funcionan
        cuenta.depositar(500.0f);

        assertEquals(2000.0f, cuenta.getSaldoDisponible(),
                    "Este test debe fallar: esperamos 2000 pero el saldo real es 1500");
    }
}
