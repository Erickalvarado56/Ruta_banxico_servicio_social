import java.util.Scanner;

public class ejercicio2While {
    public static void main(String[] args) {
        System.out.println("*** Pieles Curtidos Rodríguez: Clasificador de Lote ***");
        var consola = new Scanner(System.in);

        var grosor = 0.0;
        var sumaGrosores = 0.0;
        var totalPieles = 0;
        var contChaparrera = 0;
        var contPrenda = 0;
        var contGamuza = 0;

        while (grosor != -1) {
            System.out.print("Ingrese el grosor de la piel en mm (-1 para finalizar lote): ");
            grosor = Double.parseDouble(consola.nextLine());

            if (grosor == -1) {
                break;
            }

            if (grosor <= 0) {
                System.out.println("Lectura inválida, ignora y vuelve a medir.");
                continue;
            }

            if (grosor >= 1.2) {
                contChaparrera++;
            } else if (grosor >= 0.8) {
                contPrenda++;
            } else {
                contGamuza++;
            }

            sumaGrosores += grosor;
            totalPieles++;
        }

        if (totalPieles > 0) {
            var promedio = sumaGrosores / totalPieles;
            System.out.printf("""
                    %n--- Resumen Estadístico del Lote ---
                    Total de pieles válidas:     %d
                    Chaparrera (>= 1.2 mm):      %d
                    Prenda (0.8 - 1.19 mm):      %d
                    Gamuza (< 0.8 mm):           %d
                    Grosor promedio del lote:    %.2f mm%n
                    """, totalPieles, contChaparrera, contPrenda, contGamuza, promedio);
        } else {
            System.out.println("\nNo se registraron mediciones válidas en el lote.");
        }
    }
}
