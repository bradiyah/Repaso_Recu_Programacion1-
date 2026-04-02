
    public class Palindromo {
        public static void main(String[] args) {

            String palabra = "reconocer";
            String palabraInvertida = ""; // Empezamos con una caja de texto vacía

            // 1 y 2. Configuramos el bucle marcha atrás para el String
            // PISTA: Recuerda cómo se saca el tamaño de un String y el operador de límite
            for (int i = palabra.length() - 1; i>= 0; i--) {

                // 3. Sacamos la letra en la posición 'i' y la unimos a la palabra invertida
                palabraInvertida += palabra.charAt(i);
            }

            // 4. Comparamos la palabra original con la invertida
            // PISTA: ¡No uses == para comparar Strings!
            if (palabra.equals(palabraInvertida)) {
                System.out.println(palabra + " SÍ es un palíndromo.");
            } else {
                System.out.println(palabra + " NO es un palíndromo.");
            }
        }
    };




