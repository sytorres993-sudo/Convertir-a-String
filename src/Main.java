public class Main {

    /**
     * Método genérico que convierte un arreglo de tipo T a un arreglo de Strings
     * @param <T> Tipo genérico
     * @param arr Arreglo de elementos de tipo T
     * @return Arreglo de Strings con la representación textual de cada elemento
     */
    public static <T> String[] aTexto(T[] arr) {
        String[] resultado = new String[arr.length];
        for (int i = 0; i < arr.length; i++) {
            resultado[i] = arr[i].toString();
        }
        return resultado;
    }

    public static void main(String[] args) {
        // Prueba con Integer[]
        Integer[] numeros = {10, 20, 30, 40, 50};
        String[] numerosTexto = aTexto(numeros);
        System.out.println("Array de Integer[] convertido a String[]:");
        System.out.println("Original: [10, 20, 30, 40, 50]");
        System.out.print("Convertido: [");
        for (int i = 0; i < numerosTexto.length; i++) {
            System.out.print(numerosTexto[i]);
            if (i < numerosTexto.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]\n");

        // Prueba con Double[]
        Double[] decimales = {3.14, 2.71, 1.41, 1.73};
        String[] decimalesTexto = aTexto(decimales);
        System.out.println("Array de Double[] convertido a String[]:");
        System.out.println("Original: [3.14, 2.71, 1.41, 1.73]");
        System.out.print("Convertido: [");
        for (int i = 0; i < decimalesTexto.length; i++) {
            System.out.print(decimalesTexto[i]);
            if (i < decimalesTexto.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
