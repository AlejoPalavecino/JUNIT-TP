# Guía Completa de TDD con JUnit - Desde Cero

## Tabla de Contenidos
1. [¿Qué es TDD?](#qué-es-tdd)
2. [¿Qué es JUnit?](#qué-es-junit)
3. [Conceptos Básicos de Testing](#conceptos-básicos-de-testing)
4. [Estructura del Proyecto](#estructura-del-proyecto)
5. [Ejercicio 1: CuentaBancaria](#ejercicio-1-cuentabancaria)
6. [Ejercicio 2: ConversorTemperatura](#ejercicio-2-conversortemperatura)
7. [Ejercicio 3: ValidadorDatos](#ejercicio-3-validadordatos)
8. [Cómo Ejecutar los Ejercicios](#cómo-ejecutar-los-ejercicios)
9. [Resumen de Conceptos Clave](#resumen-de-conceptos-clave)

---

## ¿Qué es TDD?

**TDD** significa **Test-Driven Development** (Desarrollo Dirigido por Pruebas).

Es una metodología de desarrollo donde:
1. **Primero** escribes las pruebas (tests) que verifican cómo debería funcionar tu código
2. **Después** escribes el código que hace que esas pruebas pasen
3. **Finalmente** refactorizas (mejoras) el código manteniendo las pruebas funcionando

### Ciclo TDD (Red-Green-Refactor):
```
1. RED (Rojo)    → Escribes un test que falla (porque aún no existe el código)
2. GREEN (Verde) → Escribes el código mínimo para que el test pase
3. REFACTOR      → Mejoras el código sin romper los tests
```

---

## ¿Qué es JUnit?

**JUnit** es una biblioteca (framework) de Java que nos permite escribir y ejecutar pruebas automáticas.

### ¿Por qué usar JUnit?
- Verifica que tu código funciona correctamente
- Detecta errores antes de que lleguen a producción
- Te da confianza al hacer cambios (si los tests pasan, tu código funciona)
- Documenta cómo se debe usar tu código

---

## Conceptos Básicos de Testing

### 1. Aserciones (Assertions)
Las aserciones son afirmaciones que verifican si algo es verdadero. Si la aserción falla, el test falla.

#### `assertEquals(esperado, real)`
Verifica que dos valores sean iguales.
```java
assertEquals(5, 2 + 3); // ✓ Pasa: 2+3 = 5
assertEquals(10, 2 + 3); // ✗ Falla: 2+3 ≠ 10
```

#### `assertTrue(condición)`
Verifica que una condición sea verdadera.
```java
assertTrue(5 > 3); // ✓ Pasa: 5 es mayor que 3
assertTrue(2 > 5); // ✗ Falla: 2 no es mayor que 5
```

#### `assertFalse(condición)`
Verifica que una condición sea falsa.
```java
assertFalse(2 > 5); // ✓ Pasa: 2 no es mayor que 5
assertFalse(5 > 3); // ✗ Falla: 5 sí es mayor que 3
```

#### `assertThrows(TipoExcepción, código)`
Verifica que se lance una excepción específica.
```java
assertThrows(IllegalArgumentException.class, () -> {
    // Código que debería lanzar la excepción
    validador.procesarNombre(null);
});
```

#### `assertNull(objeto)`
Verifica que un objeto sea nulo.
```java
String texto = null;
assertNull(texto); // ✓ Pasa: texto es nulo
```

#### `assertNotNull(objeto)`
Verifica que un objeto NO sea nulo.
```java
String texto = "Hola";
assertNotNull(texto); // ✓ Pasa: texto no es nulo
```

### 2. Ciclo de Vida de los Tests
JUnit ejecuta ciertos métodos automáticamente en diferentes momentos:

#### `@BeforeAll`
- Se ejecuta **UNA VEZ** antes de TODAS las pruebas
- Útil para configuración inicial (conexión a BD, etc.)
- El método debe ser `static`

```java
@BeforeAll
static void inicioGeneral() {
    System.out.println("=== Iniciando todas las pruebas ===");
}
```

#### `@AfterAll`
- Se ejecuta **UNA VEZ** después de TODAS las pruebas
- Útil para limpieza final (cerrar conexiones, etc.)
- El método debe ser `static`

```java
@AfterAll
static void finGeneral() {
    System.out.println("=== Finalizadas todas las pruebas ===");
}
```

#### `@BeforeEach`
- Se ejecuta **ANTES DE CADA** prueba individual
- Útil para crear objetos frescos para cada test

```java
@BeforeEach
void setUp() {
    cuenta = new CuentaBancaria(cliente, 1000.0f);
    // Cada test tendrá una cuenta nueva con $1000
}
```

#### `@AfterEach`
- Se ejecuta **DESPUÉS DE CADA** prueba individual
- Útil para limpiar recursos después de cada test

```java
@AfterEach
void tearDown() {
    cuenta = null; // Limpia la cuenta después de cada test
}
```

### 3. Anotaciones Importantes

#### `@Test`
Marca un método como una prueba que JUnit debe ejecutar.
```java
@Test
void miPrueba() {
    // Código de la prueba
}
```

#### `@DisplayName("Descripción")`
Le da un nombre legible a la prueba (aparece en los reportes).
```java
@Test
@DisplayName("Depositar dinero aumenta el saldo correctamente")
void testDepositar() {
    // ...
}
```

---

## Estructura del Proyecto

```
JUNIT-TP/
├── src/
│   ├── main/java/           # Código fuente (clases principales)
│   │   ├── ejercicio1/
│   │   │   ├── CuentaBancaria.java
│   │   │   ├── Cliente.java
│   │   │   ├── RetirarException.java
│   │   │   └── Main.java
│   │   ├── ejercicio2/
│   │   │   ├── ConversorTemperatura.java
│   │   │   └── Main.java
│   │   └── ejercicio3/
│   │       ├── ValidadorDatos.java
│   │       └── Main.java
│   └── test/java/           # Pruebas (tests)
│       ├── ejercicio1/
│       │   └── CuentaBancariaTest.java
│       ├── ejercicio2/
│       │   └── ConversorTemperaturaTest.java
│       └── ejercicio3/
│           └── ValidadorDatosTest.java
├── build.gradle
└── README.md
```

---

## Ejercicio 1: CuentaBancaria

### 📋 Objetivo
Crear una clase que maneje operaciones bancarias (depósitos y retiros) y verificar que no se pueda retirar más dinero del disponible.

### 📝 Clases del Ejercicio

#### 1. `Cliente.java`
Representa a una persona que tiene una cuenta bancaria.
```java
public class Cliente {
    private String nombre;
    private String dni;

    // Constructor, getters y setters
}
```

#### 2. `RetirarException.java`
Excepción personalizada que se lanza cuando no hay fondos suficientes.
```java
public class RetirarException extends Exception {
    public RetirarException(String message) {
        super(message);
    }
}
```

#### 3. `CuentaBancaria.java`
Clase principal que maneja el saldo y las operaciones.

**Métodos principales:**

##### `depositar(float monto)`
- Añade dinero a la cuenta
- Solo permite depósitos con montos positivos
```java
public void depositar(float monto) {
    if (monto > 0) {
        this.saldoDisponible += monto;
    }
}
```

##### `retirar(float monto) throws RetirarException`
- Retira dinero de la cuenta
- Lanza una excepción si no hay fondos suficientes
```java
public void retirar(float monto) throws RetirarException {
    if (monto > this.saldoDisponible) {
        throw new RetirarException("Fondos insuficientes");
    }
    this.saldoDisponible -= monto;
}
```

### 🧪 Tests del Ejercicio 1 (CuentaBancariaTest.java)

#### Test 1: `testDepositarDinero()`
**¿Qué verifica?** Que al depositar dinero, el saldo aumenta correctamente.

```java
@Test
@DisplayName("Depositar dinero aumenta el saldo correctamente")
void testDepositarDinero() {
    float saldoInicial = cuenta.getSaldoDisponible(); // 1000
    float montoDeposito = 500.0f;

    cuenta.depositar(montoDeposito);

    // Verifica: saldoFinal = saldoInicial + depósito
    assertEquals(1500.0f, cuenta.getSaldoDisponible());
}
```

**Aserciones usadas:** `assertEquals`

---

#### Test 2: `testDepositarMontoNegativo()`
**¿Qué verifica?** Que depositar un monto negativo NO afecta el saldo.

```java
@Test
void testDepositarMontoNegativo() {
    float saldoInicial = cuenta.getSaldoDisponible(); // 1000

    cuenta.depositar(-100.0f); // Intenta depositar negativo

    // Verifica: el saldo no cambió
    assertEquals(saldoInicial, cuenta.getSaldoDisponible());
}
```

**Aserciones usadas:** `assertEquals`

---

#### Test 3: `testDepositarCero()`
**¿Qué verifica?** Que depositar cero NO afecta el saldo.

```java
@Test
void testDepositarCero() {
    float saldoInicial = cuenta.getSaldoDisponible();

    cuenta.depositar(0.0f);

    assertEquals(saldoInicial, cuenta.getSaldoDisponible());
}
```

**Aserciones usadas:** `assertEquals`

---

#### Test 4: `testRetirarDineroConFondosSuficientes()`
**¿Qué verifica?** Que al retirar con fondos suficientes, el saldo disminuye.

```java
@Test
void testRetirarDineroConFondosSuficientes() throws RetirarException {
    float saldoInicial = cuenta.getSaldoDisponible(); // 1000
    float montoRetiro = 300.0f;

    cuenta.retirar(montoRetiro);

    // Verifica: saldoFinal = saldoInicial - retiro
    assertEquals(700.0f, cuenta.getSaldoDisponible());
}
```

**Aserciones usadas:** `assertEquals`

---

#### Test 5: `testRetirarMasDineroDelDisponible()` ⭐ IMPORTANTE
**¿Qué verifica?** Que NO se puede retirar más dinero del que hay disponible y que se lanza una excepción.

```java
@Test
@DisplayName("No se puede retirar más dinero del disponible - Lanza excepción")
void testRetirarMasDineroDelDisponible() {
    float saldoInicial = cuenta.getSaldoDisponible(); // 1000
    float montoRetiro = 1500.0f; // Más del saldo

    // Verifica que se lanza la excepción RetirarException
    RetirarException exception = assertThrows(RetirarException.class, () -> {
        cuenta.retirar(montoRetiro);
    });

    // Verifica el mensaje de la excepción
    assertEquals("Fondos insuficientes", exception.getMessage());

    // Verifica que el saldo no cambió
    assertEquals(saldoInicial, cuenta.getSaldoDisponible());
}
```

**Aserciones usadas:** `assertThrows`, `assertEquals`

**Explicación detallada:**
1. Se intenta retirar $1500 cuando solo hay $1000
2. `assertThrows` verifica que se lance la excepción `RetirarException`
3. Se captura la excepción y se verifica su mensaje
4. Se verifica que el saldo NO cambió (la operación falló)

---

#### Test 6: `testRetirarTodoElSaldo()`
**¿Qué verifica?** Que se puede retirar exactamente todo el saldo, dejando la cuenta en 0.

```java
@Test
void testRetirarTodoElSaldo() throws RetirarException {
    float saldoInicial = cuenta.getSaldoDisponible(); // 1000

    cuenta.retirar(saldoInicial); // Retira los $1000

    assertEquals(0.0f, cuenta.getSaldoDisponible());
}
```

**Aserciones usadas:** `assertEquals`

---

#### Test 7: `testClienteNoEsNulo()`
**¿Qué verifica?** Que la cuenta tiene un cliente asignado (no es nulo).

```java
@Test
void testClienteNoEsNulo() {
    assertNotNull(cuenta.getCliente());
}
```

**Aserciones usadas:** `assertNotNull`

---

#### Test 8: `testSaldoInicialMayorCero()`
**¿Qué verifica?** Que el saldo inicial es positivo.

```java
@Test
void testSaldoInicialMayorCero() {
    assertTrue(cuenta.getSaldoDisponible() > 0);
}
```

**Aserciones usadas:** `assertTrue`

---

#### Test 9: `testMultiplesOperaciones()`
**¿Qué verifica?** Que múltiples operaciones consecutivas funcionan correctamente.

```java
@Test
void testMultiplesOperaciones() throws RetirarException {
    cuenta.depositar(500.0f);  // 1000 + 500 = 1500
    cuenta.retirar(300.0f);    // 1500 - 300 = 1200
    cuenta.depositar(200.0f);  // 1200 + 200 = 1400
    cuenta.retirar(100.0f);    // 1400 - 100 = 1300

    assertEquals(1300.0f, cuenta.getSaldoDisponible());
}
```

**Aserciones usadas:** `assertEquals`

---

### 📊 Resumen Ejercicio 1
- **Total de tests:** 10
- **Aserciones usadas:** `assertEquals`, `assertThrows`, `assertNotNull`, `assertTrue`
- **Concepto clave:** Verificar que una excepción se lance cuando no hay fondos suficientes

---

## Ejercicio 2: ConversorTemperatura

### 📋 Objetivo
Crear una clase que convierta temperaturas entre Celsius y Fahrenheit, y verificar que las conversiones son correctas.

### 📝 Clase del Ejercicio

#### `ConversorTemperatura.java`

**Métodos principales:**

##### `celsiusAFahrenheit(double celsius)`
Convierte de Celsius a Fahrenheit usando la fórmula: **F = (C × 9/5) + 32**

```java
public double celsiusAFahrenheit(double celsius) {
    return (celsius * 9.0 / 5.0) + 32.0;
}
```

##### `fahrenheitACelsius(double fahrenheit)`
Convierte de Fahrenheit a Celsius usando la fórmula: **C = (F - 32) × 5/9**

```java
public double fahrenheitACelsius(double fahrenheit) {
    return (fahrenheit - 32.0) * 5.0 / 9.0;
}
```

### 🧪 Tests del Ejercicio 2 (ConversorTemperaturaTest.java)

#### Test 1: `testCeroCelsiusAFahrenheit()`
**¿Qué verifica?** Que 0°C = 32°F (punto de congelación del agua).

```java
@Test
@DisplayName("Conversión de 0°C a Fahrenheit debe ser 32°F")
void testCeroCelsiusAFahrenheit() {
    double resultado = conversor.celsiusAFahrenheit(0);
    assertEquals(32.0, resultado, 0.01);
}
```

**Nota:** El tercer parámetro `0.01` es el **delta** (margen de error aceptable) para comparar números decimales.

**Aserciones usadas:** `assertEquals` con delta

---

#### Test 2: `testCienCelsiusAFahrenheit()`
**¿Qué verifica?** Que 100°C = 212°F (punto de ebullición del agua).

```java
@Test
void testCienCelsiusAFahrenheit() {
    double resultado = conversor.celsiusAFahrenheit(100);
    assertEquals(212.0, resultado, 0.01);
}
```

**Aserciones usadas:** `assertEquals` con delta

---

#### Test 3: `testMenosCuarentaCelsiusAFahrenheit()`
**¿Qué verifica?** Que -40°C = -40°F (punto donde ambas escalas coinciden).

```java
@Test
void testMenosCuarentaCelsiusAFahrenheit() {
    double resultado = conversor.celsiusAFahrenheit(-40);
    assertEquals(-40.0, resultado, 0.01);
}
```

**Aserciones usadas:** `assertEquals` con delta

---

#### Test 4: `testTemperaturaCorporalCelsiusAFahrenheit()`
**¿Qué verifica?** Que 37°C (temperatura corporal normal) = 98.6°F.

```java
@Test
void testTemperaturaCorporalCelsiusAFahrenheit() {
    double resultado = conversor.celsiusAFahrenheit(37);
    assertEquals(98.6, resultado, 0.01);
}
```

**Aserciones usadas:** `assertEquals` con delta

---

#### Test 5: `testTemperaturaAmbienteCelsiusAFahrenheit()`
**¿Qué verifica?** Que 25°C (temperatura ambiente) = 77°F.

```java
@Test
void testTemperaturaAmbienteCelsiusAFahrenheit() {
    double resultado = conversor.celsiusAFahrenheit(25);
    assertEquals(77.0, resultado, 0.01);
}
```

**Aserciones usadas:** `assertEquals` con delta

---

#### Tests 6-9: Conversiones inversas (Fahrenheit a Celsius)
Verifican las conversiones en sentido contrario:
- 32°F → 0°C
- 212°F → 100°C
- -40°F → -40°C
- 98.6°F → 37°C

---

#### Test 10: `testConversionBidireccional()` ⭐ IMPORTANTE
**¿Qué verifica?** Que al convertir en ambas direcciones se obtiene el valor original.

```java
@Test
@DisplayName("Conversión bidireccional: Celsius a Fahrenheit y de vuelta a Celsius")
void testConversionBidireccional() {
    double celsiusOriginal = 20.0;

    // Celsius → Fahrenheit
    double fahrenheit = conversor.celsiusAFahrenheit(celsiusOriginal);

    // Fahrenheit → Celsius
    double celsiusFinal = conversor.fahrenheitACelsius(fahrenheit);

    // Verifica que volvemos al valor original
    assertEquals(celsiusOriginal, celsiusFinal, 0.01);
}
```

**Aserciones usadas:** `assertEquals` con delta

**Explicación:** Este test verifica que las fórmulas son inversas correctas entre sí.

---

#### Test 11: `testConversorNoEsNulo()`
**¿Qué verifica?** Que el objeto conversor fue creado correctamente.

```java
@Test
void testConversorNoEsNulo() {
    assertNotNull(conversor);
}
```

**Aserciones usadas:** `assertNotNull`

---

#### Test 12: `testTemperaturaNegativaCelsius()`
**¿Qué verifica?** Que -10°C = 14°F (conversiones con temperaturas negativas).

```java
@Test
void testTemperaturaNegativaCelsius() {
    double resultado = conversor.celsiusAFahrenheit(-10);
    assertEquals(14.0, resultado, 0.01);
}
```

**Aserciones usadas:** `assertEquals` con delta

---

#### Test 13: `testCeroFahrenheitEsNegativoEnCelsius()`
**¿Qué verifica?** Que 0°F es una temperatura negativa en Celsius.

```java
@Test
void testCeroFahrenheitEsNegativoEnCelsius() {
    double resultado = conversor.fahrenheitACelsius(0);
    assertTrue(resultado < 0);
}
```

**Aserciones usadas:** `assertTrue`

---

#### Test 14: `testCienFahrenheitMayorQueCeroCelsius()`
**¿Qué verifica?** Que 100°F es mayor que 0°C.

```java
@Test
void testCienFahrenheitMayorQueCeroCelsius() {
    double resultado = conversor.fahrenheitACelsius(100);
    assertTrue(resultado > 0);
}
```

**Aserciones usadas:** `assertTrue`

---

### 📊 Resumen Ejercicio 2
- **Total de tests:** 14
- **Aserciones usadas:** `assertEquals` (con delta), `assertTrue`, `assertNotNull`
- **Concepto clave:** Uso de delta para comparar números decimales

---

## Ejercicio 3: ValidadorDatos

### 📋 Objetivo
Crear métodos que lancen excepciones cuando se les pasa un valor nulo, y verificar que las excepciones se lanzan correctamente.

### 📝 Clase del Ejercicio

#### `ValidadorDatos.java`

Esta clase tiene varios métodos que validan datos y lanzan excepciones si reciben valores nulos.

**Métodos principales:**

##### `procesarNombre(String nombre)`
Procesa un nombre y retorna un saludo. Lanza `IllegalArgumentException` si el nombre es nulo.

```java
public String procesarNombre(String nombre) {
    if (nombre == null) {
        throw new IllegalArgumentException("El nombre no puede ser nulo");
    }
    return "Hola, " + nombre;
}
```

##### `calcularLongitud(String texto)`
Calcula la longitud de un texto. Lanza `NullPointerException` si el texto es nulo.

```java
public int calcularLongitud(String texto) {
    if (texto == null) {
        throw new NullPointerException("El texto no puede ser nulo");
    }
    return texto.length();
}
```

##### `concatenar(String str1, String str2)`
Concatena dos strings. Lanza `IllegalArgumentException` si alguno es nulo.

```java
public String concatenar(String str1, String str2) {
    if (str1 == null || str2 == null) {
        throw new IllegalArgumentException("Los parámetros no pueden ser nulos");
    }
    return str1 + str2;
}
```

##### `convertirNumeroAString(Integer numero)`
Convierte un número a string. Lanza `IllegalArgumentException` si el número es nulo.

```java
public String convertirNumeroAString(Integer numero) {
    if (numero == null) {
        throw new IllegalArgumentException("El número no puede ser nulo");
    }
    return numero.toString();
}
```

### 🧪 Tests del Ejercicio 3 (ValidadorDatosTest.java)

#### Test 1: `testProcesarNombreConNulo()` ⭐ IMPORTANTE
**¿Qué verifica?** Que `procesarNombre()` lanza `IllegalArgumentException` cuando el nombre es nulo.

```java
@Test
@DisplayName("procesarNombre lanza IllegalArgumentException cuando el nombre es nulo")
void testProcesarNombreConNulo() {
    // Verifica que se lanza la excepción correcta
    IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
        validador.procesarNombre(null);
    });

    // Verifica el mensaje de la excepción
    assertEquals("El nombre no puede ser nulo", exception.getMessage());
}
```

**Aserciones usadas:** `assertThrows`, `assertEquals`

**Explicación detallada:**
1. `assertThrows` espera que el código dentro de `() -> {...}` lance una excepción
2. Si se lanza la excepción del tipo correcto, el test pasa
3. La excepción se captura en la variable `exception`
4. Se verifica que el mensaje de la excepción sea el correcto

---

#### Test 2: `testProcesarNombreValido()`
**¿Qué verifica?** Que `procesarNombre()` funciona correctamente con un nombre válido.

```java
@Test
void testProcesarNombreValido() {
    String resultado = validador.procesarNombre("Juan");
    assertEquals("Hola, Juan", resultado);
}
```

**Aserciones usadas:** `assertEquals`

---

#### Test 3: `testCalcularLongitudConNulo()` ⭐ IMPORTANTE
**¿Qué verifica?** Que `calcularLongitud()` lanza `NullPointerException` cuando el texto es nulo.

```java
@Test
void testCalcularLongitudConNulo() {
    NullPointerException exception = assertThrows(NullPointerException.class, () -> {
        validador.calcularLongitud(null);
    });

    assertEquals("El texto no puede ser nulo", exception.getMessage());
}
```

**Aserciones usadas:** `assertThrows`, `assertEquals`

**Nota:** Este método lanza un tipo diferente de excepción (`NullPointerException` en lugar de `IllegalArgumentException`).

---

#### Test 4: `testCalcularLongitudValida()`
**¿Qué verifica?** Que `calcularLongitud()` funciona correctamente con texto válido.

```java
@Test
void testCalcularLongitudValida() {
    int resultado = validador.calcularLongitud("Hola");
    assertEquals(4, resultado);
}
```

**Aserciones usadas:** `assertEquals`

---

#### Test 5: `testCalcularLongitudStringVacio()`
**¿Qué verifica?** Que `calcularLongitud()` retorna 0 para un string vacío.

```java
@Test
void testCalcularLongitudStringVacio() {
    int resultado = validador.calcularLongitud("");
    assertEquals(0, resultado);
}
```

**Aserciones usadas:** `assertEquals`

**Nota importante:** String vacío (`""`) NO es lo mismo que `null`:
- `""` es un string válido con longitud 0
- `null` significa que no hay ningún objeto

---

#### Test 6: `testValidarObjetoNulo()` ⭐ IMPORTANTE
**¿Qué verifica?** Que `validarObjetoNoNulo()` lanza excepción con objeto nulo.

```java
@Test
void testValidarObjetoNulo() {
    IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
        validador.validarObjetoNoNulo(null);
    });

    assertEquals("El objeto no puede ser nulo", exception.getMessage());
}
```

**Aserciones usadas:** `assertThrows`, `assertEquals`

---

#### Test 7: `testValidarObjetoValido()`
**¿Qué verifica?** Que `validarObjetoNoNulo()` retorna true para un objeto válido.

```java
@Test
void testValidarObjetoValido() {
    Object objeto = new Object();
    boolean resultado = validador.validarObjetoNoNulo(objeto);
    assertTrue(resultado);
}
```

**Aserciones usadas:** `assertTrue`

---

#### Test 8: `testConcatenarConStr1Nulo()` ⭐ IMPORTANTE
**¿Qué verifica?** Que `concatenar()` lanza excepción cuando el primer parámetro es nulo.

```java
@Test
void testConcatenarConStr1Nulo() {
    IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
        validador.concatenar(null, "mundo");
    });

    assertEquals("Los parámetros no pueden ser nulos", exception.getMessage());
}
```

**Aserciones usadas:** `assertThrows`, `assertEquals`

---

#### Test 9: `testConcatenarConStr2Nulo()` ⭐ IMPORTANTE
**¿Qué verifica?** Que `concatenar()` lanza excepción cuando el segundo parámetro es nulo.

```java
@Test
void testConcatenarConStr2Nulo() {
    IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
        validador.concatenar("Hola", null);
    });

    assertEquals("Los parámetros no pueden ser nulos", exception.getMessage());
}
```

**Aserciones usadas:** `assertThrows`, `assertEquals`

---

#### Test 10: `testConcatenarConAmbosNulos()` ⭐ IMPORTANTE
**¿Qué verifica?** Que `concatenar()` lanza excepción cuando ambos parámetros son nulos.

```java
@Test
void testConcatenarConAmbosNulos() {
    assertThrows(IllegalArgumentException.class, () -> {
        validador.concatenar(null, null);
    });
}
```

**Aserciones usadas:** `assertThrows`

---

#### Test 11: `testConcatenarValido()`
**¿Qué verifica?** Que `concatenar()` funciona correctamente con strings válidos.

```java
@Test
void testConcatenarValido() {
    String resultado = validador.concatenar("Hola ", "mundo");
    assertEquals("Hola mundo", resultado);
}
```

**Aserciones usadas:** `assertEquals`

---

#### Test 12: `testConvertirNumeroNulo()` ⭐ IMPORTANTE
**¿Qué verifica?** Que `convertirNumeroAString()` lanza excepción cuando el número es nulo.

```java
@Test
void testConvertirNumeroNulo() {
    IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
        validador.convertirNumeroAString(null);
    });

    assertEquals("El número no puede ser nulo", exception.getMessage());
}
```

**Aserciones usadas:** `assertThrows`, `assertEquals`

---

#### Test 13: `testConvertirNumeroValido()`
**¿Qué verifica?** Que `convertirNumeroAString()` funciona con un número válido.

```java
@Test
void testConvertirNumeroValido() {
    String resultado = validador.convertirNumeroAString(42);
    assertEquals("42", resultado);
}
```

**Aserciones usadas:** `assertEquals`

---

#### Test 14: `testConvertirNumeroNegativo()`
**¿Qué verifica?** Que `convertirNumeroAString()` funciona con números negativos.

```java
@Test
void testConvertirNumeroNegativo() {
    String resultado = validador.convertirNumeroAString(-10);
    assertEquals("-10", resultado);
}
```

**Aserciones usadas:** `assertEquals`

---

#### Test 15: `testValidadorNoEsNulo()`
**¿Qué verifica?** Que el objeto validador fue creado correctamente.

```java
@Test
void testValidadorNoEsNulo() {
    assertNotNull(validador);
}
```

**Aserciones usadas:** `assertNotNull`

---

### 📊 Resumen Ejercicio 3
- **Total de tests:** 16
- **Aserciones usadas:** `assertThrows`, `assertEquals`, `assertTrue`, `assertNotNull`
- **Concepto clave:** Verificar que se lancen excepciones con valores nulos

---

## Cómo Ejecutar los Ejercicios

### 1. Compilar el proyecto
```bash
./gradlew build
```

### 2. Ejecutar TODOS los tests
```bash
./gradlew test
```

### 3. Ejecutar tests de un ejercicio específico
```bash
# Ejercicio 1
./gradlew test --tests ejercicio1.CuentaBancariaTest

# Ejercicio 2
./gradlew test --tests ejercicio2.ConversorTemperaturaTest

# Ejercicio 3
./gradlew test --tests ejercicio3.ValidadorDatosTest
```

### 4. Ejecutar el Main de cada ejercicio
```bash
# Ejercicio 1
java -cp "build/classes/java/main" ejercicio1.Main

# Ejercicio 2
java -cp "build/classes/java/main" ejercicio2.Main

# Ejercicio 3
java -cp "build/classes/java/main" ejercicio3.Main
```

---

## Resumen de Conceptos Clave

### 1. Estructura de un Test
```java
@Test
@DisplayName("Descripción legible del test")
void nombreDelTest() {
    // 1. ARRANGE (Preparar): Configurar los datos de prueba
    CuentaBancaria cuenta = new CuentaBancaria(cliente, 1000.0f);

    // 2. ACT (Actuar): Ejecutar el código a probar
    cuenta.depositar(500.0f);

    // 3. ASSERT (Afirmar): Verificar el resultado
    assertEquals(1500.0f, cuenta.getSaldoDisponible());
}
```

### 2. Cuándo usar cada aserción

| Aserción | Cuándo usarla | Ejemplo |
|----------|---------------|---------|
| `assertEquals(esperado, real)` | Verificar que dos valores sean iguales | `assertEquals(5, suma(2, 3))` |
| `assertTrue(condición)` | Verificar que algo es verdadero | `assertTrue(edad > 18)` |
| `assertFalse(condición)` | Verificar que algo es falso | `assertFalse(lista.isEmpty())` |
| `assertThrows(Excepción, código)` | Verificar que se lanza una excepción | `assertThrows(IllegalArgumentException.class, () -> validar(null))` |
| `assertNull(objeto)` | Verificar que un objeto es nulo | `assertNull(resultado)` |
| `assertNotNull(objeto)` | Verificar que un objeto NO es nulo | `assertNotNull(cliente)` |

### 3. Diferencia entre tipos de excepciones

| Excepción | Cuándo usarla |
|-----------|---------------|
| `IllegalArgumentException` | Cuando un parámetro tiene un valor inválido (incluido null) |
| `NullPointerException` | Cuando se intenta usar un objeto que es null |
| Excepciones personalizadas | Para errores específicos del dominio (ej: `RetirarException`) |

### 4. Orden de ejecución del ciclo de vida
```
@BeforeAll (se ejecuta 1 vez)
  ↓
@BeforeEach → @Test (test 1) → @AfterEach
  ↓
@BeforeEach → @Test (test 2) → @AfterEach
  ↓
@BeforeEach → @Test (test 3) → @AfterEach
  ↓
@AfterAll (se ejecuta 1 vez)
```

### 5. Buenas prácticas

✅ **Hacer:**
- Un test debe verificar una sola cosa
- Los nombres de los tests deben ser descriptivos
- Usar `@DisplayName` para descripciones legibles
- Cada test debe ser independiente (no depender de otros tests)
- Usar `@BeforeEach` para crear objetos frescos para cada test

❌ **Evitar:**
- Tests que dependen del orden de ejecución
- Tests que modifican estado compartido
- Tests demasiado largos o complicados
- Tests sin aserciones

---

## 🎯 Conclusión

Este proyecto demuestra los conceptos fundamentales de TDD y JUnit:

1. **Ejercicio 1 (CuentaBancaria):** Manejo de excepciones personalizadas y validación de lógica de negocio
2. **Ejercicio 2 (ConversorTemperatura):** Pruebas con números decimales y conversiones bidireccionales
3. **Ejercicio 3 (ValidadorDatos):** Validación exhaustiva de excepciones con valores nulos

Cada ejercicio tiene tests completos que verifican tanto los casos exitosos como los casos de error, siguiendo las mejores prácticas de TDD.

---

**📚 Para estudiar:**
1. Lee cada sección del README
2. Revisa el código de las clases en `src/main/java/ejercicioX/`
3. Analiza los tests en `src/test/java/ejercicioX/`
4. Ejecuta los tests y observa los resultados
5. Modifica el código y observa cómo los tests detectan los cambios
6. Intenta escribir tus propios tests siguiendo los ejemplos

**¡Éxito en tu aprendizaje de TDD y JUnit!** 🚀
