package ejercicio3;

/**
 * Clase Main para demostrar el funcionamiento de ValidadorDatos - Ejercicio 3
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 3: VALIDADOR DE DATOS (EXCEPCIONES CON VALORES NULOS) ===\n");

        ValidadorDatos validador = new ValidadorDatos();

        // 1. procesarNombre con valor válido
        System.out.println("--- Test 1: procesarNombre con valor válido ---");
        try {
            String resultado = validador.procesarNombre("Juan");
            System.out.println("Resultado: " + resultado);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // 2. procesarNombre con valor nulo
        System.out.println("\n--- Test 2: procesarNombre con valor nulo ---");
        try {
            String resultado = validador.procesarNombre(null);
            System.out.println("Resultado: " + resultado);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada: " + e.getClass().getSimpleName());
            System.out.println("Mensaje: " + e.getMessage());
        }

        // 3. calcularLongitud con valor válido
        System.out.println("\n--- Test 3: calcularLongitud con valor válido ---");
        try {
            int longitud = validador.calcularLongitud("Hola mundo");
            System.out.println("Longitud: " + longitud);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // 4. calcularLongitud con valor nulo
        System.out.println("\n--- Test 4: calcularLongitud con valor nulo ---");
        try {
            int longitud = validador.calcularLongitud(null);
            System.out.println("Longitud: " + longitud);
        } catch (NullPointerException e) {
            System.out.println("Excepción capturada: " + e.getClass().getSimpleName());
            System.out.println("Mensaje: " + e.getMessage());
        }

        // 5. concatenar con valores válidos
        System.out.println("\n--- Test 5: concatenar con valores válidos ---");
        try {
            String resultado = validador.concatenar("Hola ", "mundo");
            System.out.println("Resultado: " + resultado);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // 6. concatenar con primer parámetro nulo
        System.out.println("\n--- Test 6: concatenar con primer parámetro nulo ---");
        try {
            String resultado = validador.concatenar(null, "mundo");
            System.out.println("Resultado: " + resultado);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada: " + e.getClass().getSimpleName());
            System.out.println("Mensaje: " + e.getMessage());
        }

        // 7. convertirNumeroAString con valor válido
        System.out.println("\n--- Test 7: convertirNumeroAString con valor válido ---");
        try {
            String resultado = validador.convertirNumeroAString(42);
            System.out.println("Resultado: " + resultado);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // 8. convertirNumeroAString con valor nulo
        System.out.println("\n--- Test 8: convertirNumeroAString con valor nulo ---");
        try {
            String resultado = validador.convertirNumeroAString(null);
            System.out.println("Resultado: " + resultado);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada: " + e.getClass().getSimpleName());
            System.out.println("Mensaje: " + e.getMessage());
        }

        System.out.println("\n=== Todas las validaciones completadas ===");
    }
}
