import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
            int[] vetor = new int[4];
            Scanner teclado = new Scanner(System.in);

            for(int contador =0; contador <vetor.length; contador ++){
            System.out.println("Digite um valor");
            vetor[contador] = teclado.nextInt();
            

            }
                System.out.println("=========================");
                System.out.println("Valores de nosso vetor");

            for(int contador = 0; contador < vetor.length; contador ++){
                System.out.println(vetor[contador]);
            }
            teclado.close();

                System.out.println("==========================");
                System.out.println("Item 3 - soma dos valores de Array");

              //declaramos primeiro a variavel//
              
              int soma = 0;

              for(int i = 0; i < vetor.length; i++){
                soma = soma + vetor[1];
              }

              System.out.println("Valor total da suma: " + soma);

              teclado.close();


    }
}
