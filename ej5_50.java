import java.util.Scanner;

public class ej5_50 {
  public static void main(String[] args) {
    Scanner s = new Scanner(System.in);

    System.out.print("Introduzca la altura (5 como mínimo): ");
    int altura = Integer.parseInt(s.nextLine());

    System.out.print("Introduzca el número de espacios entre los números (1 como mínimo): ");
    int espacios = Integer.parseInt(s.nextLine());

    // Fila 1
    System.out.print("*");
    for (int i = 0; i < espacios; i++) {
      System.out.print(" ");
    }
    System.out.print("****");
    for (int i = 0; i < espacios; i++) {
      System.out.print(" ");
    }
    System.out.println("****");

    // Fila 2
    System.out.print("*");
    for (int i = 0; i < espacios; i++) {
      System.out.print(" ");
    }
    System.out.print("*   "); // 3 espacios para mantener el ancho de 4
    for (int i = 0; i < espacios; i++) {
      System.out.print(" ");
    }
    System.out.println("*");

    // Fila 3 (igual que la fila 1)
    System.out.print("*");
    for (int i = 0; i < espacios; i++) {
      System.out.print(" ");
    }
    System.out.print("****");
    for (int i = 0; i < espacios; i++) {
      System.out.print(" ");
    }
    System.out.println("****");

    // Parte inferior del 5 (filas variables)
    for (int fila = 0; fila < altura - 4; fila++) {
      System.out.print("*");
      for (int i = 0; i < espacios; i++) {
        System.out.print(" ");
      }
      System.out.print("   *"); // 3 espacios a la izquierda para alinear a la derecha
      for (int i = 0; i < espacios; i++) {
        System.out.print(" ");
      }
      System.out.println("   *"); // 3 espacios a la izquierda para alinear a la derecha
    }

    // Última fila (igual que la primera)
    System.out.print("*");
    for (int i = 0; i < espacios; i++) {
      System.out.print(" ");
    }
    System.out.print("****");
    for (int i = 0; i < espacios; i++) {
      System.out.print(" ");
    }
    System.out.println("****");
    
    s.close();
  }
}
