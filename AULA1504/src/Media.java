import java.util.Scanner;

public class Media {
   public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double nota1;
        double nota2;
        double media;
     //Perguntar Nota1//
        System.out.println("Digite nota 1: ");
            nota1 = teclado.nextDouble();
     //Perguntar Nota2//
        System.out.println("Digite nota 2: ");
            nota2 = teclado.nextDouble();
     //Cálculo//
            media = (nota1 + nota2) / 2.0;
     //Se for media>9//
        if (media > 9) {
            System.out.println("Parabéns! Excelente desempenho! "); 
        }
            System.out.println("A média final é : " + media);
        }
        }


