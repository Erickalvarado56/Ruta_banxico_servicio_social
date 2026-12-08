import java.util.Scanner;

public class ejercicio1While {
    public static void main(String[] args) {
        System.out.println("EJERCICIO 1: ELECTRONICA - MONITOR DE DESCARGA DE BATERIA");
        var consola = new Scanner(System.in);

        var voltaje = 12.6;
        var ciclos = 0;

        while (voltaje > 9.6) {
            System.out.print("\nIngrese el consumo de corriente actual (A): ");
            var corriente = Double.parseDouble(consola.nextLine());

            if (corriente <= 0) {
                System.out.println("Lectura inválida: La corriente debe ser mayor a 0 A.");
                continue;
            }

            voltaje -= corriente * 0.25;
            ciclos++;

            if (voltaje > 10.8) {
                System.out.printf("Estado Óptimo: %.2f V%n", voltaje);
            } else if (voltaje > 9.6) {
                System.out.printf("ALERTA DE BATERÍA BAJA: %.2f V (Preparar aterrizaje/apagado)%n", voltaje);
            } else {
                System.out.printf("CORTE DE SEGURIDAD ACTIVADO: %.2f V%n", voltaje);
            }
        }

        System.out.printf("%n--- Resumen de Operación ---%nCiclos totales soportados: %d%n", ciclos);
    }
}
