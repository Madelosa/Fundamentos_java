import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        String nome;
        int idade;
        double altura; 
        String cidade;

        Scanner teclado = new Scanner(System.in);

        System.out.println("Qual é seu nome?:");
        nome = teclado.nextLine();
        System.out.println("Olá, " + nome );

        System.out.println("Qual é sua idade?:");
        idade = teclado.nextInt();
        System.out.println("Você tem " + idade + " anos");

        System.out.println("Qual é sua altura?:");
        altura = teclado.nextDouble();
        System.out.println("Você tem " + altura + " centimetros");

        teclado.nextLine();

        System.out.println("Em que cidade você mora?");
        cidade = teclado.nextLine();
        System.out.println("Você mora em " + cidade);



    }
}
