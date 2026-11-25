import java.sql.SQLOutput;
import java.util.Scanner;

public class reservasHotel {
    public static void main(String[] args) {
        System.out.println("Sistema de reserva de hotel");

         final var conVistamar = 190.50;
         final var sinVistamar = 150.50;

         var consola = new Scanner(System.in);

        System.out.println("Cual es su nombre?");
        var nombreCliente = consola.nextLine().trim();

        System.out.println("Cuantos dias se quedará en el hotel?");
        var diasHospedaje = Integer.parseInt(consola.nextLine());

        System.out.print("¿Cuarto con vista al mar (true/false)? ");
        var tieneVistaMar = Boolean.parseBoolean(consola.nextLine().trim());

        // Cálculo del costo total usando operador ternario
        var costoTotal = tieneVistaMar ? (diasHospedaje * conVistamar) : (diasHospedaje * sinVistamar);

        // Mostrar detalles de la reservación
        System.out.printf("""
                %n--------- Detalles de la Reservación ---------
                Cliente: %s
                Días de estadía: %d
                Costo total: $%.2f
                Cuarto con vista al mar: %s
                """, nombreCliente, diasHospedaje, costoTotal, tieneVistaMar ? "Sí" : "No");
    }
}