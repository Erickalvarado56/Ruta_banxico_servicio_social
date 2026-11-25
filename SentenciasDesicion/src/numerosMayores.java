import java.util.Scanner;

public class numerosMayores {
    public static void main(String[] args) {
            System.out.println("*** El Mayor de 2 Números ***");

            var consola = new Scanner(System.in);

            System.out.print("Proporciona el número 1: ");
            var numero1 = Integer.parseInt(consola.nextLine().trim());

            System.out.print("Proporciona el número 2: ");
            var numero2 = Integer.parseInt(consola.nextLine().trim());

            // Comparación usando operador ternario
            var numeroMayor = (numero1 > numero2) ? numero1 : numero2;
            System.out.println("El número mayor es: " + numeroMayor);
        }
    }
