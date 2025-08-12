import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresar edad de Pepito: ");
        int edadP = sc.nextInt();
        System.out.print("Ingresar edad de Juan: ");
        int edadJ = sc.nextInt();

        System.out.println("¿Pepito es mayor que Juan? " + (edadP > edadJ));
        System.out.println("¿Juan es mayor que Pepito? " + (edadJ > edadP));
        System.out.println("¿Pepito y Juan tienen la misma edad? " + (edadP == edadJ));
    }
}