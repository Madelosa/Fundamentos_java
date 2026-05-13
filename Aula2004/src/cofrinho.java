import java.util.Scanner;

public class cofrinho {
     public static void main(String[] args) { 
    
double moedaDigitada;
double soma = 0;
Scanner teclado = new Scanner(System.in);

do{

    System.out.println("Digite o valor das moedas: ");
    moedaDigitada= teclado.nextDouble(); 
    soma = soma + moedaDigitada;

} while (moedaDigitada != 0 ); 
    
    {

    System.out.println("Você guardou um total de R$ " + soma);
    teclado.close(); 
   } 
}
}