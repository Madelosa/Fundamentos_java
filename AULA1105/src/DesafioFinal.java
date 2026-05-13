import java.util.Scanner;
import java.util.Arrays;

public class DesafioFinal {
    public static void main(String[] args) {
        
        int numeroAlunos;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Quantos alunos tem na sala");
        numeroAlunos = teclado.nextInt();

        double [] notas = new double[numeroAlunos];

        for(int i = 0; i < notas.length; i++){
            System.out.println("Digite a nota do aluno " + i);
            notas[i] = teclado.nextDouble();
        }

        double soma = 0;
 
        for(double nota : notas){
            soma = soma + nota;
        }

        double media = soma / numeroAlunos;
        System.out.println("Média da turma: " + media);

        Arrays.sort(notas);

        System.out.print("Menor notas: " + notas[0]);
        
        System.out.print("Maior nota: " + notas[notas.length - 1]);







    }
}
