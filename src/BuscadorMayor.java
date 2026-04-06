public class BuscadorMayor {
    public static void main(String[] args) {

        int[] notas = {4, 7, 9, 2, 8, 10, 5};

        // 1. Coronamos al PRIMER elemento del array como el rey temporal.
        // ¿Qué índice ponemos entre los corchetes?
        int mayor = notas[0];

        // 2 y 3. Recorremos el resto del array.
        // Ojo al límite para no salirnos (la trampa mortal) y al paso.
        for (int i = 1; i < notas.length; i++) {

            // 4 y 5. Si el número actual de la vuelta 'i' es más grande que nuestro 'mayor'...
            if (notas[i] >mayor) {

                // ...¡Tenemos un nuevo rey!
                mayor = notas[i];
            }
        }

        System.out.println("La nota más alta es un: " + mayor);
    }
}
