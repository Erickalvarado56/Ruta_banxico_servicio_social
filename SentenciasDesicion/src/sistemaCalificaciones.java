import java.util.Scanner;

public class sistemaCalificaciones {
    public static void main(String[] args) {
        System.out.println("***Sistema de calificaciones***");

        var consola = new Scanner(System.in);
        System.out.print("Proporciona una calificacion porfavor del 0 al 10: ");
        var calificacion = Double.parseDouble(consola.nextLine());
        var calificacionLetra = "";

        if (calificacion >= 9 && calificacion <= 10)
            calificacionLetra = "A";
        else if (calificacion >= 8 && calificacion < 9)
            calificacionLetra = "B";
        else if (calificacion >= 7 && calificacion < 8)
            calificacionLetra = "C";
        else if (calificacion >= 6 && calificacion < 7)
            calificacionLetra = "D";
        else if (calificacion < 6)
            calificacionLetra = "F";
        else
            calificacionLetra = "Clificacion invalida";
        System.out.printf("Calificacion %.1f es equivalente a %s", calificacion, calificacionLetra);



    }
}
