import java.util.Scanner;

public class Restaurante {
    public static void main(String[] args) {
       Scanner teclado = new Scanner(System.in);

       double ValorTotal;
       int NumeroDePessoas;
       double Taxa;
       double ValorUnitario;

       //Perguntar valor total//
       System.out.println("Digite o valor Total: ");
       ValorTotal = teclado.nextDouble();
       //Preguntar o número de pessoas//
       System.out.println("Digite o número de pessoas: ");
       NumeroDePessoas = teclado.nextInt();
       //Preguntar a taxa de serviço//
       System.out.println("Digite a taxa de serviço :");
       Taxa = teclado.nextDouble();
       //Calcular taxa de serviço//
       Taxa = ValorTotal * (Taxa / 100);
       //Valor total com taxa//
       ValorTotal = ValorTotal + Taxa;
       //Dividir por pessoas//
       ValorUnitario = ValorTotal / NumeroDePessoas;
       //Mostrar valor Unitario//
       System.out.println("Valor unitario: " + ValorUnitario + "$");
    }
}
