package ejercicio1;

/**
 * Clase Main para demostrar el funcionamiento de CuentaBancaria - Ejercicio 1
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 1: CUENTA BANCARIA ===\n");

        try {
            // Crear cliente
            Cliente cliente = new Cliente("Pedro Sanchez", "12345678");
            System.out.println("Cliente: " + cliente.getNombre() + " (DNI: " + cliente.getDni() + ")");

            // Crear cuenta con saldo inicial
            CuentaBancaria cuenta = new CuentaBancaria(cliente, 10000f);
            System.out.println("Saldo inicial: $" + cuenta.getSaldoDisponible());

            // Realizar depósito
            System.out.println("\n--- Depositando $5000 ---");
            cuenta.depositar(5000f);
            System.out.println("Saldo después del depósito: $" + cuenta.getSaldoDisponible());

            // Realizar retiro válido
            System.out.println("\n--- Retirando $3000 ---");
            cuenta.retirar(3000f);
            System.out.println("Saldo después del retiro: $" + cuenta.getSaldoDisponible());

            // Intentar retiro inválido (más del saldo disponible)
            System.out.println("\n--- Intentando retirar $20000 (más del saldo disponible) ---");
            cuenta.retirar(20000f);
            System.out.println("Este mensaje no debería aparecer");

        } catch (RetirarException e) {
            System.out.println("ERROR: " + e.getMessage());
            System.out.println("\nLa excepción fue capturada correctamente.");
        }
    }
}
