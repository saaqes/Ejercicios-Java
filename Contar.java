import java.util.Scanner;

public class Contar {
      public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Agrega un número: ");

        if (scanner.hasNextInt()) {
            int numero = scanner.nextInt();
            numero = Math.abs(numero);

            int digitos;

            if (numero == 0) {
                digitos = 1;
            } else {
                digitos = 0;
                while (numero > 0) {
                    numero = numero / 10;
                    digitos++;
                }
            }

            System.out.println("El número tiene " + digitos + " dígitos.");
        } else {
            System.out.println("Error. ingresa un número.");
        }

        scanner.close();
    }
}