import java.util.Scanner;

public class Arreglos2 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String acumulador = "";
        double[] arrayNumeros = new double[3];
        System.out.println("Usuario, ingrese 3 números, por favor: ");
        for(int i =0 ; i < arrayNumeros.length; i++) {
            System.out.print("\n -Ingrese " + (i+1) + "° número: ");
            arrayNumeros[i] = sc.nextDouble();
        }
         for(int i =0 ; i < arrayNumeros.length; i++){
            acumulador = acumulador + arrayNumeros[i] + ", ";
        }
        System.out.println("\nLos números ingresados en el array son: " + acumulador);
        sc.close();

        //RESULTADO: Los números ingresados en el array son:: (arrayNumeros[0]), (arrayNumeros[1]), (arrayNumeros[2]),
    }
}
