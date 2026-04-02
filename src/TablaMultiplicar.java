import java.util.Scanner;

public class TablaMultiplicar {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Dime un número para calcular su tabla: ");
            // 1. ¿Cómo leemos el número entero que escribe el usuario?
            int numero = sc.nextInt();

            System.out.println("--- TABLA DEL " + numero + " ---");

            // 2 y 3. Configuramos el bucle para que dé exactamente 10 vueltas (del 1 al 10)
            for (int i = 1; i <= 10; i++) {

                int resultado = numero * i; // Calculamos la multiplicación

                // 4 y 5. ¿Cómo comprobamos si el 'resultado' es un número par?
                if (resultado  % 2 == 0) {
                    System.out.println(numero + " x " + i + " = " + resultado + " -> ES PAR");
                } else {
                    System.out.println(numero + " x " + i + " = " + resultado);
                }
            }
        }

};
