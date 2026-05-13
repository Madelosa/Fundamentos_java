import java.util.Scanner;

public class notaFaculdade {
    public static void main(String[] args) throws Exception {

       Double nota1;
       Double nota2;
       Double mediaAritmetica;

       Scanner teclado = new Scanner(System.in);
       
       System.out.println("Digite nota 1:");
       nota1 = teclado.nextDouble();

       System.out.println("Digite nota 2:");
       nota2 = teclado.nextDouble();

        System.out.println((mediaAritmetica = nota1 + nota2 / 2));

       if (mediaAritmetica >= 7.0) {
            System.out.println("Aluno Aprovado!");
       } else if (mediaAritmetica >= 5.0 && mediaAritmetica <= 6.9) {
            System.out.println("Aluno em Recuperação");
       } else {
            System.out.println("Reprovado!");
       }



}
}