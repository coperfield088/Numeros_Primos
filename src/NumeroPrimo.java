import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * PROGRAMA DE TEORÍA DE NÚMEROS
 *
 * Este programa implementa tres algoritmos fundamentales de teoría de números:
 * 1. Verificación de primalidad por conteo de divisores
 * 2. Verificación de coprimalidad usando el Algoritmo de Euclides
 * 3. Determinación de posición ordinal usando la Criba de Eratóstenes
 *
 * COMPONENTES MATEMÁTICOS Y LÓGICOS:
 * - Operadores relacionales: ==, !=, <=, <, >
 * - Operadores lógicos: ! (negación)
 * - Estructuras condicionales: if-else, switch-case
 * - Estructuras iterativas: do-while, for, while
 * - Operador aritmético: % (módulo)
 */
public class NumeroPrimo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op;

        // ESTRUCTURA ITERATIVA: do-while
        // Componente lógico: ciclo que se repite mientras la condición sea verdadera
        do {
            System.out.println("MENU:");
            System.out.println("1. Verificar si N es primo");
            System.out.println("2. Verificar coprimalidad");
            System.out.println("3. Posición de número primo");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            op = sc.nextInt();

            // ESTRUCTURA CONDICIONAL: switch-case
            // Componente lógico: selección múltiple basada en el valor de 'op'
            switch (op) {

                case 1:
                    System.out.print("Digite N: ");
                    int N = sc.nextInt();

                    // ESTRUCTURA CONDICIONAL: if-else
                    // Componente lógico: decisión binaria basada en el resultado de esPrimo()
                    if (esPrimo(N)) {
                        System.out.println("Es primo");
                    } else {
                        System.out.println("No es primo");
                    }
                    break;

                case 2:
                    System.out.print("Digite A: ");
                    int A = sc.nextInt();
                    System.out.print("Digite B: ");
                    int B = sc.nextInt();

                    // ESTRUCTURA CONDICIONAL: if-else
                    // COMPONENTE MATEMÁTICO: Coprimalidad (dos números son coprimos si MCD(A,B) = 1)
                    if (sonCoprimos(A, B)) {
                        System.out.println("Son coprimos");
                    } else {
                        System.out.println("No son coprimos");
                    }
                    break;

                case 3:
                    System.out.print("Digite N: ");
                    int num = sc.nextInt();

                    // COMPONENTE MATEMÁTICO: Criba de Eratóstenes
                    // Genera lista de todos los números primos hasta 100,000
                    List<Integer> listaPrimos = criba(100000);

                    // OPERADOR LÓGICO: ! (negación)
                    // OPERADOR RELACIONAL: contains() verifica pertenencia al conjunto
                    if (!listaPrimos.contains(num)) {
                        System.out.println(num + " NO es número primo");
                    } else {
                        // Determina la posición ordinal del número primo
                        // (indexOf devuelve índice base 0, se suma 1 para posición real)
                        int pos = listaPrimos.indexOf(num) + 1;
                        System.out.println("La posición de " + num + " es: " + pos);
                    }
                    break;

                case 4:
                    System.out.println("Salir");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        // OPERADOR RELACIONAL: !=
        // Condición de parada del ciclo
        } while (op != 4);

        sc.close();
    }

    /**
     * ALGORITMO 1: VERIFICACIÓN DE PRIMALIDAD
     *
     * COMPONENTE MATEMÁTICO:
     * Definición: Un número primo es un entero mayor que 1 que tiene exactamente
     * dos divisores: 1 y él mismo.
     *
     * Método: Conteo exhaustivo de divisores
     * - Se cuentan todos los divisores de n
     * - Si el conteo es exactamente 2, entonces n es primo
     *
     * COMPONENTES LÓGICOS:
     * - Operador relacional: <= (línea 95)
     * - Estructura condicional: if (líneas 95, 98)
     * - Estructura iterativa: for (línea 97)
     * - Operador aritmético: % (módulo) para verificar divisibilidad (línea 98)
     * - Operador relacional: == para comparar divisores (líneas 98, 100)
     *
     * @param n Número a verificar
     * @return true si n es primo, false en caso contrario
     */
    public static boolean esPrimo(int n) {
        // OPERADOR RELACIONAL: <=
        // COMPONENTE MATEMÁTICO: Por definición, números ≤ 1 no son primos
        if (n <= 1) return false;

        int contador = 0;

        // ESTRUCTURA ITERATIVA: for
        // Recorre todos los números de 1 a n
        for (int i = 1; i <= n; i++) {
            // OPERADOR ARITMÉTICO: % (módulo)
            // COMPONENTE MATEMÁTICO: n % i == 0 significa que i divide a n
            // OPERADOR RELACIONAL: ==
            if (n % i == 0) contador++;
        }

        // OPERADOR RELACIONAL: ==
        // COMPONENTE MATEMÁTICO: Un número es primo si y solo si tiene exactamente 2 divisores
        return contador == 2;
    }

    /**
     * ALGORITMO 2: VERIFICACIÓN DE COPRIMALIDAD
     *
     * COMPONENTE MATEMÁTICO:
     * Definición: Dos números A y B son coprimos (o primos relativos) si su
     * Máximo Común Divisor es 1, es decir: MCD(A, B) = 1
     *
     * Esto significa que A y B no comparten factores primos.
     *
     * COMPONENTE LÓGICO:
     * - Operador relacional: == (línea 137)
     *
     * @param a Primer número
     * @param b Segundo número
     * @return true si a y b son coprimos, false en caso contrario
     */
    public static boolean sonCoprimos(int a, int b) {
        // OPERADOR RELACIONAL: ==
        // COMPONENTE MATEMÁTICO: Verifica si MCD(a,b) = 1
        return mcd(a, b) == 1;
    }

    /**
     * ALGORITMO DE EUCLIDES PARA CALCULAR EL MCD
     *
     * COMPONENTE MATEMÁTICO:
     * El Algoritmo de Euclides se basa en el principio:
     * MCD(a, b) = MCD(b, a mod b)
     *
     * Ejemplo: MCD(48, 18)
     * - MCD(48, 18) = MCD(18, 48 % 18) = MCD(18, 12)
     * - MCD(18, 12) = MCD(12, 18 % 12) = MCD(12, 6)
     * - MCD(12, 6) = MCD(6, 12 % 6) = MCD(6, 0)
     * - Cuando b = 0, el MCD es a = 6
     *
     * COMPONENTES LÓGICOS:
     * - Estructura iterativa: while (línea 157)
     * - Operador relacional: != (línea 157)
     * - Operador aritmético: % (módulo) (línea 159)
     *
     * @param a Primer número
     * @param b Segundo número
     * @return El Máximo Común Divisor de a y b
     */
    public static int mcd(int a, int b) {
        // ESTRUCTURA ITERATIVA: while
        // OPERADOR RELACIONAL: !=
        // El ciclo continúa mientras b no sea 0
        while (b != 0) {
            int temp = b;
            // OPERADOR ARITMÉTICO: %
            // COMPONENTE MATEMÁTICO: Calcula el residuo de la división a/b
            b = a % b;
            a = temp;
        }
        // COMPONENTE MATEMÁTICO: Cuando b = 0, a contiene el MCD
        return a;
    }

    /**
     * ALGORITMO 3: CRIBA DE ERATÓSTENES
     *
     * COMPONENTE MATEMÁTICO:
     * La Criba de Eratóstenes es un algoritmo antiguo para encontrar todos los
     * números primos hasta un límite dado.
     *
     * Principio matemático:
     * - Todo número compuesto tiene al menos un divisor primo ≤ √n
     * - Si un número p es primo, todos sus múltiplos (2p, 3p, 4p, ...) son compuestos
     *
     * Proceso:
     * 1. Marcar todos los números como potencialmente primos
     * 2. Para cada número primo p encontrado (empezando desde 2):
     *    - Marcar todos los múltiplos de p (empezando desde p²) como compuestos
     * 3. Los números que quedan marcados como primos son efectivamente primos
     *
     * COMPONENTES LÓGICOS:
     * - Arreglo booleano para marcar primos/compuestos (línea 198)
     * - Estructura iterativa: for (líneas 204, 206, 214)
     * - Operadores relacionales: <=, < (líneas 204, 206, 214)
     * - Estructura condicional: if (línea 205, 215)
     * - Operaciones aritméticas: *, + (líneas 204, 206)
     *
     * @param limite Número máximo hasta el cual generar primos
     * @return Lista ordenada de todos los números primos hasta 'limite'
     */
    public static List<Integer> criba(int limite) {
        // Arreglo booleano: true = primo, false = compuesto
        boolean[] esPrimo = new boolean[limite + 1];

        // Inicialmente, todos los números se marcan como primos
        Arrays.fill(esPrimo, true);

        // COMPONENTE MATEMÁTICO: 0 y 1 no son primos por definición
        esPrimo[0] = false;
        esPrimo[1] = false;

        // ESTRUCTURA ITERATIVA: for
        // COMPONENTE MATEMÁTICO: Solo necesitamos verificar hasta √limite
        // porque todo compuesto n tiene un divisor ≤ √n
        // OPERADOR RELACIONAL: <=
        for (int i = 2; i * i <= limite; i++) {
            // ESTRUCTURA CONDICIONAL: if
            // Si i sigue marcado como primo
            if (esPrimo[i]) {
                // ESTRUCTURA ITERATIVA: for anidado
                // COMPONENTE MATEMÁTICO: Marcar todos los múltiplos de i como compuestos
                // Empezamos desde i² porque los múltiplos menores ya fueron marcados
                // Ejemplo: Si i=5, empezamos en 25 porque 10,15,20 ya fueron marcados por 2 y 3
                for (int j = i * i; j <= limite; j += i) {
                    // COMPONENTE MATEMÁTICO: j es múltiplo de i, por tanto compuesto
                    esPrimo[j] = false;
                }
            }
        }

        // Construir lista con los números que quedaron marcados como primos
        List<Integer> lista = new ArrayList<>();
        // ESTRUCTURA ITERATIVA: for
        for (int i = 2; i <= limite; i++) {
            // ESTRUCTURA CONDICIONAL: if
            if (esPrimo[i]) lista.add(i);
        }
        return lista;
    }
}