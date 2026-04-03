
public class SumaMatriz {
    public static void main(String[] args) {

        // Creamos una matriz de 3x3 directamente con datos
        int[][] matriz = {
                {1, 2, 3},  // Fila 0
                {4, 5, 6},  // Fila 1
                {7, 8, 9}   // Fila 2
        };

        int sumaTotal = 0;

        // 1. Bucle EXTERNO para recorrer las FILAS
        for (int f = 0; f < matriz.length; f++) {

            // 2. Bucle INTERNO para recorrer las COLUMNAS de la fila actual 'f'
            for (int c = 0; c < matriz[f].length; c++) {

                // 3 y 4. Sumamos a 'sumaTotal' el número en la posición exacta
                sumaTotal += matriz[f][c];
            }
        }

        System.out.println("La suma de todos los números es: " + sumaTotal);
    }
}
