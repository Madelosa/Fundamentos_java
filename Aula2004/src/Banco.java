import java.util.Scanner;

public class Banco {
 
     public static void main(String[] args) {

    int operaçao;
    Scanner teclado = new Scanner(System.in);

    do{

    System.out.println("1 - Saldo");
    System.out.println("2 - Saque");
    System.out.println("3 - Sair");
    operaçao = teclado.nextInt();

    switch (operaçao) {
    case 1:
        System.out.println("Excibindo Saldo...");
        break;
    case 2:
        System.out.println("Iniciando saque...");
        break;
    case 3:
        System.out.println("Encerrado Sistema...");
        break;
    default:
        System.out.println("Operção Invalida...");
        break;


}









     }

}
