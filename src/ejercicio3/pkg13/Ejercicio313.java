package ejercicio3.pkg13;

import java.util.Scanner;

/**
 *
 * @author Leonardo
 */
public class Ejercicio313 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        OperacionesAlgebraicas operacion1 = new OperacionesAlgebraicas();
        Scanner entrada = new Scanner(System.in);

        System.out.println("===== SUMA DE NUMEROS =====");

        // Suma de dos enteros
        System.out.print("Ingresa el primer numero entero: ");
        int n1 = entrada.nextInt();

        System.out.print("Ingresa el segundo numero entero: ");
        int n2 = entrada.nextInt();

        int resultadoEnteros = operacion1.sumaDeNumeros(n1, n2);
        System.out.println("La suma de los dos enteros es: " + resultadoEnteros);

        System.out.println("\nAhora suma de tres numeros doubles:");

        // Suma de tres doubles
        System.out.print("Ingresa el primer numero double: ");
        double num1 = entrada.nextDouble();

        System.out.print("Ingresa el segundo numero double: ");
        double num2 = entrada.nextDouble();

        System.out.print("Ingresa el tercer numero double: ");
        double num3 = entrada.nextDouble();

        double resultadoDoubles = operacion1.sumaDeNumeros(num1, num2, num3);
        System.out.println("La suma de los tres numeros doubles es: " + resultadoDoubles);
    }
}
