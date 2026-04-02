import java.util.Scanner;

public class SumaPares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        int sumaPares = 0;

        System.out.println("Introduce números para sumar los pares (escribe 0 para salir):");

        // 1. Iniciamos el bucle
        do {
            System.out.print("Número: ");
            // 2. Leemos el número entero por teclado
            numero = sc.nextInt();

            // 3. Comprobamos si el número es par
            if (numero != 0 && numero % 2 == 0) {
                // 4. Sumamos el número usando la asignación compuesta
                sumaPares += numero;
            }

        } while (numero != 0); // 5. Repetimos mientras el número NO sea 0

        System.out.println("La suma total de los pares es: " + sumaPares);
    }
}




