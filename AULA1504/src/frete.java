import java.util.Scanner;

public class frete {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double valorCompra;
        double desconto = 0;
        double frete = 30;
        double valorFinal;

        //Perguntar valor da conta//
        System.out.println("Digite o valor da compra? R$ :");
        valorCompra = teclado.nextDouble();

        //calculo frete//
        valorFinal = valorCompra + frete;
        

        if (valorCompra >= 300) {
            System.out.println("Valor da compra: " + valorCompra + " R$");
            System.out.println("Valor de Frete : " + desconto + " R$");
            System.out.println("Valor final: " + valorCompra + " R$");
        }else{
            System.out.println("Valor da conpra: " + valorCompra + "R$");
            System.out.println("Valor de Frete: " + frete + " R$");
            System.out.println("Valor final: " + valorFinal + " R$");
            teclado.close();
        }

    }
}
