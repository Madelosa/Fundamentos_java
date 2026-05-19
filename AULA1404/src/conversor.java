import java.util.Scanner;

public class conversor {
    public static void main(String[] args) {
    
    int segundos;
    int horas;
    int minutos;
    int segundosRestantes;

    Scanner teclado = new Scanner(System.in);     
        //Perguntar o valor em segundos//
    System.out.print("Digite um tempo em segundos: ");
    segundos = teclado.nextInt();
        //Cálculos//
    horas = segundos / 3600;
    segundosRestantes = segundos % 3600;
    minutos = segundosRestantes / 60;
    segundos = segundosRestantes % 60;
        //Mostrar resultado Formatado//
    System.out.println("Tempo total: " + horas + "h " + minutos + "min " + segundosRestantes + "s ");

    }
}
