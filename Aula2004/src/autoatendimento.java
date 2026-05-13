import java.util.Scanner;

public class autoatendimento {
    public static void main(String[] args) throws Exception { 

        int Digite;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite número: ");
        System.out.println("1 - Consultar saldo");
        System.out.println("2 - Fazer um pix ");
        System.out.println("3 - Falar com atendente ");
        Digite = teclado.nextInt();

        switch (Digite) {
            case 1:
                System.out.println("Consultar Saldo");
                
                break;

            case 2:
                System.out.println("Fazer um pix");
                
                break;

            case 3:
                System.out.println("Falar com Atendente");

                break;

              default:
                System.out.println("Opcão Invalida");   

        }
        }
}
