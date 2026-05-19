import java.util.Scanner;

public class nota {
    public static void main(String[] args) {
        int nota;
        Scanner teclado = new Scanner(System.in);
        //Solicitar nota//
        System.out.println("Digite sua nota: ");
            nota = teclado.nextInt();
        if (nota >= 9) {
            System.out.println("Excelente Desempenho!");
        }else if (nota >= 7) {
            System.out.println("Bom Desempenho!");
        }else if (nota > 5) {
            System.out.println("Passo de ano!");
        }else{
            System.out.println("Esta Reprovado!");
        }
    }
}
