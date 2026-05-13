import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
       double nota;
       int frequencia;
       Scanner teclado = new Scanner(System.in);

       System.out.println("Digite sua nota:");
       nota = teclado.nextDouble();

       System.out.println("Digite a frequencia:");
       frequencia = teclado.nextInt();
       if (nota >= 7.0 && frequencia >= 75) {
            System.out.println("Aprovado!");
       } else if (nota >= 5.0 && nota <= 6.9 &&frequencia >=75) {
            System.out.println("Recuperação");
       } else {
            System.out.println("Reprovado!");
       }





    }
}
