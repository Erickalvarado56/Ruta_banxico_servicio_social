import java.util.Scanner;

public class aplicacionFitness {
    public static void main(String[] args) {
        System.out.println("APLICACION FITNESS");

        final var META_PASOS_DIARIO = 10000;
        final var CALORIAS_POR_PASO = 0.04;

        // Pedimos los valores al usuario
        var consola = new Scanner(System.in);

        System.out.print("Cual es tu nombre? ");
        var nombreUsuario = consola.nextLine().trim();

        System.out.print("Cuantos pasos has dado hoy? ");
        var pasosDiarios = Integer.parseInt(consola.nextLine().trim());

        // Verificar si alcanzó la meta de pasos diarios
        var metaAlcanzada = (pasosDiarios >= META_PASOS_DIARIO) ? "Si :)" : "No :(";

        var caloriasQuemadas = pasosDiarios * CALORIAS_POR_PASO;

        System.out.printf("""
                %nUsuario: %s
                Pasos dados hoy: %d
                Calorias quemadas: %.2f Kcal
                Meta de pasos diarios alcanzados: %s
                ----------------------------------------
                La meta de pasos diarios es de: %d pasos
                """, nombreUsuario, pasosDiarios, caloriasQuemadas, metaAlcanzada, META_PASOS_DIARIO);
    }
}
