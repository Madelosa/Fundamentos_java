import java.util.Scanner;

public class mercadinho {
     public static void main(String[] args) throws Exception {

    String nomeDoProduto;
    double valorUnitario;
    int quantidade;
    double valorFinal;
    
    Scanner teclado = new Scanner(System.in);


     System.out.println("Digite o nome do produto:");
       nomeDoProduto = teclado.nextLine();

          teclado.nextLine();

     System.out.println("Digite o Valor Unitario:");
       valorUnitario = teclado.nextDouble();

     System.out.println("Digite a quantidade:");
       quantidade = teclado.nextInt();

     System.out.println((nomeDoProduto ) + (valorUnitario * quantidade));
       

    }



}