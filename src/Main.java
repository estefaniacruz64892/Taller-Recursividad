public class Main {

    public static void main(String[] args) {

        // Ejercicio 1
        System.out.println("Ejercicio 1: ");
        System.out.println("3 x 4 = " + Ejercicios.multiplicar(3, 4));
        System.out.println("5 x 0 = " + Ejercicios.multiplicar(5, 0));

        // Ejercicio 2
        System.out.println("\nEjercicio 2: ");
        System.out.println("sumaPares(3) = " + Ejercicios.sumaPares(3));


        // Ejercicio 3
        System.out.println("\nEjercicio 3: ");
        int[] arr1 = {10, 20, 30, 40, 50};
        Ejercicios.imprimir(arr1, 0);
        System.out.println();

        // Ejercicio 4
        System.out.println("\nEjercicio 4: ");
        System.out.println("'banana' tiene " + Ejercicios.contarLetra("banana", 'a') + " 'a'");


        // Ejercicio 5
        System.out.println("\nEjercicio 5: ");
        System.out.println("longitud(\"hola\") = " + Ejercicios.longitud("hola"));


        // Ejercicio 6
        System.out.println("\nEjercicio 6: ");
        Ejercicios.cuenta(5);
        System.out.println();

        // Ejercicio 7
        System.out.println("\n Ejercicio 7: ");
        System.out.println(Ejercicios.eliminarPrimero("banana", 'a'));


        // Ejercicio 8
        System.out.println("\n Ejercicio 8: ");
        int[] arr2 = {1, 2, 3, 4, 5};
        Ejercicios.invertir(arr2, 0, arr2.length - 1);
        Ejercicios.imprimir(arr2, 0);
        System.out.println();

        // Ejercicio 9
        System.out.println("\nEjercicio 9: ");
        int[] ord   = {1, 3, 5, 7};
        int[] desor = {1, 5, 3, 7};
        System.out.println("{1,3,5,7} ordenado: " + Ejercicios.estaOrdenado(ord,   0));
        System.out.println("{1,5,3,7} ordenado: " + Ejercicios.estaOrdenado(desor, 0));

        // Ejercicio 10
        System.out.println("\nEjercicio 10: ");
        System.out.println("10 en binario: " + Ejercicios.aBinario(10));


        // Ejercicio 11
        System.out.println("\nEjercicio 11: ");
        for (int i = 0; i <= 8; i++) {
            System.out.print("P(" + i + ")=" + Ejercicios.padovan(i) + " ");
        }
        System.out.println();

        // Ejercicio 12
        System.out.println("\nEjercicio 12: ");
        System.out.println(Ejercicios.sinVocales("Mascota"));


        // Ejercicio 13
        System.out.println("\nEjercicio 13: ");
        System.out.println("mcd(48, 18) = " + Ejercicios.mcd(48, 18));


        // Ejercicio 14
        System.out.println("\nEjercicio 14: ");
        System.out.println("7  es primo: " + Ejercicios.esPrimo(7,  6));
        System.out.println("9  es primo: " + Ejercicios.esPrimo(9,  8));


        // Ejercicio 15
        System.out.println("\nEjercicio 15: ");
        int[] arr3 = {1, 2, 3, 4, 5, 6};
        System.out.println("sumaParesArray = " + Ejercicios.sumaParesArray(arr3, 0));

        // Ejercicio 16
        System.out.println("\nEjercicio 16: ");
        Ejercicios.triangulo(4);

        // Ejercicio 17
        System.out.println("\nEjercicio 17: ");
        System.out.println("Caminos en grilla 3x3: " + Ejercicios.caminos(3, 3, 0, 0));


        // Ejercicio 18
        System.out.println("\nEjercicio 18: permutaciones(\"abc\")");
        Ejercicios.permutaciones("", "abc");

        // Ejercicio 19
        System.out.println("\nEjercicio 19: ");
        int[] monedas = {1, 5, 10};
        System.out.println("Formas de hacer 10 con {1,5,10}: "
                + Ejercicios.coinChange(monedas, 10, 0));

        // Ejercicio 20
        System.out.println("\nEjercicio 20: ");
        boolean[][] laberinto = {
                {true,  true,  false},
                {false, true,  false},
                {false, true,  true }
        };
        System.out.println("¿Tiene solución? " + Ejercicios.resolverLaberinto(laberinto, 0, 0));

    }
}
