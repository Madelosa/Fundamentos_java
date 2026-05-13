import java.util.Scanner;

public class restaurante {
     public static void main(String[] args) throws Exception {

        Double valorConta;
        int numeroPessoas;
        int taxaServiço;
        double valorFinal;
        double valorUnitario;

        Scanner teclado = new Scanner(System.in);

        System.out.println("Qual é o valor da Conta?");
        valorConta = teclado.nextDouble();

        System.out.println("Qual é o número de pessoas?");
        numeroPessoas = teclado.nextInt();

        System.out.println("Qual a porcentagem da taxa de serviço?");
        taxaServiço = teclado.nextInt();

        valorFinal = (taxaServiço * 100 / valorConta) + valorConta;
        valorUnitario = valorFinal /numeroPessoas;

        System.out.println("O valor final por pessoa é de R$" + valorUnitario);

     }
}

