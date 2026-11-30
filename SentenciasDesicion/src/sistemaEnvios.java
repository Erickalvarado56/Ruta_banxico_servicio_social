import java.util.Scanner;

public class sistemaEnvios {
    public static void main(String[] args) {
        System.out.println("***Sistema de envios***");
        final var costoNacional = 10;
        final var costoInternacional = 20;
        var consola = new Scanner(System.in);

        System.out.print("Proporcione si su envio es nacional o internacional:");
        var envio = consola.nextLine().strip().toLowerCase();

        System.out.print("Proporcione el peso de su paquete:");
        var peso = Double.parseDouble(consola.nextLine());

        Double costopaquete = switch (envio) {
            case "nacional" -> peso * costoNacional;
            case "internacional" -> peso * costoInternacional;
            default -> {
                System.out.println("Destino invalido, ingrese nacional o internacional");
                yield null;
            }
        };

        if (costopaquete != null) {
            System.out.printf("El costo del paquete es: $%.2f%n", costopaquete);
        }

        consola.close();
    }
}

