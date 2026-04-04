public class BuscadorMatriz {
    public static void main(String[] args) {

        // Nuestro mapa del tesoro
        int[][] tablero = {
                {2, 5, 1},  // Fila 0
                {8, 4, 9},  // Fila 1
                {3, 7, 6}   // Fila 2
        };

        int tesoro = 7; // El número que buscamos

        // 1. Bucle de FILAS: ¿Cuál es el límite correcto?
        for (int f = 0; f < tablero.length; f++) {

            // 2. Bucle de COLUMNAS: ¿Cuál es el límite correcto para la fila 'f'?
            for (int c = 0; c < tablero[f].length; c++) {

                // 3 y 4. ¿Cómo preguntamos si la caja actual tiene el tesoro dentro?
                if (tablero[f][c] == tesoro) {

                    System.out.println("¡Tesoro encontrado!");
                    System.out.println("Coordenadas -> Fila: " + f + " | Columna: " + c);

                }
            }
        }
    }
}
