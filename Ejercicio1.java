import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese su peso en kg: ");
        double peso = sc.nextDouble();
        System.out.println("Ingrese su altura en metros (ejemplo 1,65): ");
        double altura = sc.nextDouble();

        double imc = (peso/(altura * altura));
        int imcEntero = (int) imc;

        System.out.println("IMC decimal: " + imc);
        System.out.println("IMC entero: " + imcEntero);
    }
}