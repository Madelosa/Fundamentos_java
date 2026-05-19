import java.util.Scanner;
public class usuario {
    public static void main(String[] args) {
        int numero;
        Scanner teclado = new Scanner(System.in);
        //Solicitar numero ao usuario//
        System.out.println("Digite um número interiro: ");
            numero = teclado.nextInt();
        //Se for par//
        if (numero % 2 == 0) {
            System.out.println("O número é par!");
        } else {
            System.out.println("O número é impar!");
        }
        teclado.close();
    }
}
