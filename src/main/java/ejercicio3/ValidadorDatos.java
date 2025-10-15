package ejercicio3;

/**
 * Clase que valida datos y lanza excepciones cuando se pasan valores nulos
 */
public class ValidadorDatos {

    /**
     * Procesa un nombre y retorna un mensaje de saludo
     *
     * @param nombre el nombre a procesar
     * @return mensaje de saludo con el nombre
     * @throws IllegalArgumentException si el nombre es nulo
     */
    public String procesarNombre(String nombre) {
        if (nombre == null) {
            throw new IllegalArgumentException("El nombre no puede ser nulo");
        }
        return "Hola, " + nombre;
    }

    /**
     * Calcula la longitud de un texto
     *
     * @param texto el texto a medir
     * @return longitud del texto
     * @throws NullPointerException si el texto es nulo
     */
    public int calcularLongitud(String texto) {
        if (texto == null) {
            throw new NullPointerException("El texto no puede ser nulo");
        }
        return texto.length();
    }

    /**
     * Valida que un objeto no sea nulo
     *
     * @param objeto el objeto a validar
     * @return true si el objeto no es nulo
     * @throws IllegalArgumentException si el objeto es nulo
     */
    public boolean validarObjetoNoNulo(Object objeto) {
        if (objeto == null) {
            throw new IllegalArgumentException("El objeto no puede ser nulo");
        }
        return true;
    }

    /**
     * Concatena dos strings
     *
     * @param str1 primer string
     * @param str2 segundo string
     * @return concatenación de ambos strings
     * @throws IllegalArgumentException si alguno de los parámetros es nulo
     */
    public String concatenar(String str1, String str2) {
        if (str1 == null || str2 == null) {
            throw new IllegalArgumentException("Los parámetros no pueden ser nulos");
        }
        return str1 + str2;
    }

    /**
     * Convierte un número a su representación en string
     *
     * @param numero el número a convertir
     * @return representación en string del número
     * @throws IllegalArgumentException si el número es nulo
     */
    public String convertirNumeroAString(Integer numero) {
        if (numero == null) {
            throw new IllegalArgumentException("El número no puede ser nulo");
        }
        return numero.toString();
    }
}
