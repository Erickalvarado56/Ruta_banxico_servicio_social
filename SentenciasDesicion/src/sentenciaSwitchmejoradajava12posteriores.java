public class sentenciaSwitchmejoradajava12posteriores {
    public static void main(String[] args) {
        System.out.println("Dia semana");
        var dia = 5;

        switch (dia){
            case 1 -> System.out.println("LUNES");
            case 2 -> System.out.println("MARTES");
            case 3 -> System.out.println("MIERCOLES");
            case 4 -> System.out.println("JUEVES");
            case 5 -> System.out.println("VIERNES");
            case 6 -> System.out.println("SABADO");
            case 7 -> System.out.println("DOMINGO");
            default -> System.out.println("Dia invalido: "+ dia);

        }

    }
}
