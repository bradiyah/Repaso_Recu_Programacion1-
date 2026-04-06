import java.util.Scanner;

public class MenuExamen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        // 1. Queremos que el menú se muestre AL MENOS una vez. ¿Qué palabra va aquí?
        do {
            System.out.println("--- MENÚ PRINCIPAL ---");
            System.out.println("1. Saludar");
            System.out.println("2. Despedir");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt();

            // 2. Evaluamos la variable 'opcion' para ver qué número exacto es
            switch (opcion) {
                case 1:
                    System.out.println("¡Hola, futuro programador!");
                    // 3. ¿Qué falta aquí para que no ejecute también el caso 2?
                    break;
                case 2:
                    System.out.println("¡Hasta pronto!");
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                // 4. Si el usuario mete un 8 o un 9, ¿qué palabra clave captura el resto de casos?
                default:
                System.out.println("Opción incorrecta. Inténtalo de nuevo.");
            }

            // 5. ¿Cuál es el operador de comparación para que el bucle se REPITA mientras la opción NO sea 0?
        } while (opcion != 0);
    }
}
