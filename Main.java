import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.print("Seleccione una operación (1-4): ");
        int operacion = scanner.nextInt();

        // Pedir el primer número racional
        System.out.println("\nPrimer Número Racional");
        System.out.print("Ingrese el numerador: ");
        int num1 = scanner.nextInt();
        System.out.print("Ingrese el denominador: ");
        int den1 = scanner.nextInt();
        Racional r1 = new Racional(num1, den1);

        // Pedir el segundo número racional
        System.out.println("\nSegundo Número Racional");
        System.out.print("Ingrese el numerador: ");
        int num2 = scanner.nextInt();
        System.out.print("Ingrese el denominador: ");
        int den2 = scanner.nextInt();
        Racional r2 = new Racional(num2, den2);

        // Realizar la operación elegida
        Racional resultado = null;
        switch (operacion) {
            case 1:
                resultado = r1.sumar(r2);
                break;
            case 2:
                resultado = r1.restar(r2);
                break;
            case 3:
                resultado = r1.multiplicar(r2);
                break;
            case 4:
                resultado = r1.dividir(r2);
                break;
            default:
                System.out.println("Opción de operación no válida.");
                scanner.close();
                return;
        }

        // Elegir formato de salida
        System.out.println("1. Imprimir como Fracción");
        System.out.println("2. Imprimir como Decimal");
        System.out.print("Seleccione una opción (1-2): ");
        int opcionFormato = scanner.nextInt();

        System.out.print("\nEl resultado es: ");

        // Imprimir según la elección de salida
        if (opcionFormato == 1) {
            resultado.imprimirFraccion();
        } else if (opcionFormato == 2) {
            System.out.print("Ingrese el número de decimales de precisión: ");
            int precision = scanner.nextInt();
            System.out.print("Resultado: ");
            resultado.imprimirFlotante(precision);
        } else {
            System.out.println("Opción de formato no válida.");
        }

        scanner.close();
    }
}