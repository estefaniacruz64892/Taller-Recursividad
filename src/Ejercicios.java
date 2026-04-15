public class Ejercicios {

    // Ejercicio 1
    // Caso base: b == 0 → 0
    // Caso recursivo: a + multiplicar(a, b-1)

    public static int multiplicar(int a, int b) {
        if (b == 0) return 0;
        return a + multiplicar(a, b - 1);
    }


    // Ejercicio 2
    // Caso base: n == 0 → 0
    // Caso recursivo: 2*n + sumaPares(n-1)
    public static int sumaPares(int n) {
        if (n == 0) return 0;
        return 2 * n + sumaPares(n - 1);
    }

    // Ejercici 3
    // Caso base: i == arr.length
    // Caso recursivo: imprimir + avanzar índice

    public static void imprimir(int[] arr, int i) {
        if (i == arr.length) return;
        System.out.print(arr[i] + " ");
        imprimir(arr, i + 1);
    }

    // Ejercicio 4
    // Caso base: string vacío
    // Caso recursivo: sumar coincidencia + resto

    public static int contarLetra(String s, char c) {
        if (s.isEmpty()) return 0;
        int suma = (s.charAt(0) == c) ? 1 : 0;
        return suma + contarLetra(s.substring(1), c);
    }

    // Ejercicio 5
    // Caso base: "" → 0
    // Caso recursivo: 1 + resto

    public static int longitud(String s) {
        if (s.equals("")) return 0;
        return 1 + longitud(s.substring(1));
    }

    // Ejercicio 6
    // Caso base: n == 0
    // Caso recursivo: primero llamada, luego imprime

    public static void cuenta(int n) {
        if (n == 0) return;
        cuenta(n - 1);
        System.out.print(n + " ");
    }

    // Ejercicio 7
    // Caso base: string vacío
    // Caso recursivo: si coincide elimina, si no concatena

    public static String eliminarPrimero(String s, char c) {
        if (s.isEmpty()) return "";
        if (s.charAt(0) == c) return s.substring(1);
        return s.charAt(0) + eliminarPrimero(s.substring(1), c);
    }



    // Ejercicio 8
    // Caso base: inicio >= fin
    // Caso recursivo: intercambiar + acercar punteros

    public static void invertir(int[] arr, int inicio, int fin) {
        if (inicio >= fin) return;
        int temp = arr[inicio];
        arr[inicio] = arr[fin];
        arr[fin] = temp;
        invertir(arr, inicio + 1, fin - 1);
    }

    // Ejercicio 9
    // Caso base: último elemento
    // Caso recursivo: comparar y avanzar

    public static boolean estaOrdenado(int[] arr, int i) {
        if (i >= arr.length - 1) return true;
        if (arr[i] >= arr[i + 1]) return false;
        return estaOrdenado(arr, i + 1);
    }

    // Ejercicio 10
    // Caso base: n == 0
    // Caso recursivo: dividir entre 2 + residuo

    public static String aBinario(int n) {
        if (n == 0) return "";
        return aBinario(n / 2) + (n % 2);
    }

    // Ejercicio 11
    // Caso base: n=0,1,2 → 1
    // Caso recursivo: n-2 + n-3

    public static int padovan(int n) {
        if (n == 0 || n == 1 || n == 2) return 1;
        return padovan(n - 2) + padovan(n - 3);
    }

    // Ejercicio 12
    // Caso base: vacío
    // Caso recursivo: ignorar o concatenar

    public static String sinVocales(String s) {
        if (s.isEmpty()) return "";
        char c = s.charAt(0);
        if ("aeiouAEIOU".indexOf(c) != -1) {
            return sinVocales(s.substring(1));
        }
        return c + sinVocales(s.substring(1));
    }

    // Ejercicio 13
    // Caso base: b == 0
    // Caso recursivo: mcd(b, a % b)

    public static int mcd(int a, int b) {
        if (b == 0) return a;
        return mcd(b, a % b);
    }

    // Ejercicio 14
    // Caso base: divisor == 1
    // Caso recursivo: probar divisor-1

    public static boolean esPrimo(int n, int divisor) {
        if (divisor == 1) return true;
        if (n % divisor == 0) return false;
        return esPrimo(n, divisor - 1);
    }

    // Ejercicio 15
    // Caso base: fin del array
    // Caso recursivo: sumar si es par

    public static int sumaParesArray(int[] arr, int i) {
        if (i == arr.length) return 0;
        int valor = (arr[i] % 2 == 0) ? arr[i] : 0;
        return valor + sumaParesArray(arr, i + 1);
    }

    // Ejercicio 16
    // Caso base: n == 0
    // Caso recursivo: imprimir después de la llamada

    public static void triangulo(int n) {
        if (n == 0) return;
        triangulo(n - 1);
        for (int i = 0; i < n; i++) {
            System.out.print("*");
        }
        System.out.println();
    }

    // Ejercicio 17
    // Caso base: llegar → 1
    // Caso inválido: salir → 0

    public static int caminos(int f, int c, int i, int j) {
        if (i >= f || j >= c) return 0;
        if (i == f - 1 && j == c - 1) return 1;
        return caminos(f, c, i + 1, j) + caminos(f, c, i, j + 1);
    }


    // Ejercicio 18
    // Caso base: restante vacío
    // Caso recursivo: elegir letra y permutar resto

    public static void permutaciones(String prefijo, String restante) {
        if (restante.isEmpty()) {
            System.out.println(prefijo);
            return;
        }

        for (int i = 0; i < restante.length(); i++) {
            char letra = restante.charAt(i);
            String nuevoPrefijo = prefijo + letra;
            String nuevoRestante = restante.substring(0, i) + restante.substring(i + 1);
            permutaciones(nuevoPrefijo, nuevoRestante);
        }
    }

    // Ejercicio 19
    // Caso base: cantidad == 0 → 1
    // Caso inválido: <0 o sin monedas → 0

    public static int coinChange(int[] monedas, int cantidad, int i) {
        if (cantidad == 0) return 1;
        if (cantidad < 0 || i >= monedas.length) return 0;

        int usar = coinChange(monedas, cantidad - monedas[i], i);
        int noUsar = coinChange(monedas, cantidad, i + 1);

        return usar + noUsar;
    }

    // Ejercicio 20
    // Caso base: llegada
    // Caso inválido: fuera o bloqueado

    public static boolean resolverLaberinto(boolean[][] lab, int i, int j) {
        int n = lab.length;

        if (i < 0 || j < 0 || i >= n || j >= n || !lab[i][j]) return false;

        if (i == n - 1 && j == n - 1) return true;

        lab[i][j] = false;

        return resolverLaberinto(lab, i + 1, j) ||
                resolverLaberinto(lab, i - 1, j) ||
                resolverLaberinto(lab, i, j + 1) ||
                resolverLaberinto(lab, i, j - 1);
    }


}


