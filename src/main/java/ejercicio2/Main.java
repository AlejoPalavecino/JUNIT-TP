package ejercicio2;

/**
 * Clase Main para demostrar el funcionamiento de ConversorTemperatura - Ejercicio 2
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 2: CONVERSOR DE TEMPERATURA ===\n");

        ConversorTemperatura conversor = new ConversorTemperatura();

        // Conversiones de Celsius a Fahrenheit
        System.out.println("--- Conversiones de Celsius a Fahrenheit ---");
        System.out.println("0°C = " + conversor.celsiusAFahrenheit(0) + "°F");
        System.out.println("25°C = " + conversor.celsiusAFahrenheit(25) + "°F");
        System.out.println("37°C = " + conversor.celsiusAFahrenheit(37) + "°F");
        System.out.println("100°C = " + conversor.celsiusAFahrenheit(100) + "°F");
        System.out.println("-40°C = " + conversor.celsiusAFahrenheit(-40) + "°F");

        // Conversiones de Fahrenheit a Celsius
        System.out.println("\n--- Conversiones de Fahrenheit a Celsius ---");
        System.out.println("32°F = " + conversor.fahrenheitACelsius(32) + "°C");
        System.out.println("77°F = " + conversor.fahrenheitACelsius(77) + "°C");
        System.out.println("98.6°F = " + conversor.fahrenheitACelsius(98.6) + "°C");
        System.out.println("212°F = " + conversor.fahrenheitACelsius(212) + "°C");
        System.out.println("-40°F = " + conversor.fahrenheitACelsius(-40) + "°C");

        // Conversión bidireccional
        System.out.println("\n--- Conversión bidireccional ---");
        double celsiusOriginal = 20.0;
        double fahrenheit = conversor.celsiusAFahrenheit(celsiusOriginal);
        double celsiusFinal = conversor.fahrenheitACelsius(fahrenheit);
        System.out.println(celsiusOriginal + "°C → " + fahrenheit + "°F → " + celsiusFinal + "°C");
        System.out.println("Verificación: ¿El valor es el mismo? " + (celsiusOriginal == celsiusFinal));
    }
}
