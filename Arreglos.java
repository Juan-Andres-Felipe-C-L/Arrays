public class Arreglos {
     public static void main(String[] args) {
        String acumulador ="";
        int[] arrayNumeros = {3, 6, 9};
        for(int i = 0; i < arrayNumeros.length; i++){
            acumulador = acumulador + arrayNumeros[i] + ", ";
        }
        System.out.println("El contenido del arreglo es: " + acumulador);

        //RESULTADO: El contenido del arreglo es: 3, 6, 9,
     }
}
