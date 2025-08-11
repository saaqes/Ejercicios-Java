import java.util.Scanner;

public class Suma{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa un número entero: ");

        if (scanner.hasNextInt()) {
            int numero = scanner.nextInt();
            numero = Math.abs(numero); 

            int suma = 0;

            while (numero > 0) {
                int digito = numero % 10;
                suma += digito;
                numero /= 10;
            }

            System.out.println("La suma de los dígitos es: " + suma);
        } else {
            System.out.println("Error. Debes ingresar un número entero.");
        }

        scanner.close();
    }
}
