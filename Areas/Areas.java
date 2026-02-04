import java.util.Scanner;

public class AreasFiguras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String opcion;
        boolean salir = false;

        do {
            System.out.println("--- MENÚ DE ÁREAS ---");
            System.out.println("Área del Triángulo");
            System.out.println("Área del Cuadrado");
            System.out.println("Área del Trapecio");
            System.out.println("Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.next();

            switch (opcion) {
                case "T":
                    System.out.print("Ingresa la base del triángulo: ");
                    double baseT = sc.nextDouble();
                    System.out.print("Ingresa la altura del triángulo: ");
                    double alturaT = sc.nextDouble();
                    double areaTriangulo = (baseT * alturaT) / 2;
                    System.out.println("El área del triángulo es: " + areaTriangulo);
                    break;

                case "C":
                    System.out.print("Ingresa el lado del cuadrado: ");
                    double lado = sc.nextDouble();
                    double areaCuadrado = lado * lado;
                    System.out.println("El área del cuadrado es: " + areaCuadrado);
                    break;

                case "R":
                    System.out.print("Ingresa la base mayor del trapecio: ");
                    double baseMayor = sc.nextDouble();
                    System.out.print("Ingresa la base menor del trapecio: ");
                    double baseMenor = sc.nextDouble();
                    System.out.print("Ingresa la altura del trapecio: ");
                    double alturaTrap = sc.nextDouble();
                    double areaTrapecio = (baseMayor + baseMenor) * alturaTrap / 2;
                    System.out.println("El área del trapecio es: " + areaTrapecio);
                    break;

                case "S":
                    System.out.println("Programa finalizado.");
                    salir = true;
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (!salir);

        sc.close();
    }
}