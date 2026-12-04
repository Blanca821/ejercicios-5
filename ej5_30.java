
public class ej5_30 {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("Introduzca la primera hora");
        int hora = scanner.nextInt();
        System.out.println("Número el dia de la semana (1)");
        int dia = scanner.nextInt();
        System.out.println("Introduzca la segunda hora");
        int hora2 = scanner.nextInt();
        System.out.println("Número el dia de la semana (2)");
        int dia2 = scanner.nextInt();
        if (dia2 < dia) {
            System.out.println("El dia 2 no puede ser menor que el dia 1");
            return;
        }
        else if (dia2 == dia && hora2 < hora) {
            System.out.println("La hora 2 no puede ser menor que la hora 1 si el dia 2 es igual al dia 1");
            return;
        }
        else{
            int tiempoTranscurrido = (dia2 * 24 + hora2) - (dia * 24 + hora);
            System.out.println(tiempoTranscurrido + " horas");
            scanner.close();
        }
    }
}
