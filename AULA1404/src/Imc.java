import java.util.Scanner;

public class Imc {
    public static void main(String[] args) {

    double peso;
    double altura;
    double imc;

    Scanner teclado = new Scanner(System.in);
        //perguntar o peso//
    System.out.println("Digite seu peso? ");
    peso = teclado.nextDouble();
        //perguntar a altura//
    System.out.println("Digite a sua altura? ");
    altura = teclado.nextDouble();
        //cálculos//
    imc = peso / Math.pow(altura, 2);
        //mostrar o valor na tela//
    System.out.println("O IMC é " + imc);
    }
}
