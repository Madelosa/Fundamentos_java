import java.util.Scanner;

public class cinema {
    public static void main(String[] args) throws Exception {
    
    int idade;
    String estudante;
    double valorEntrada = 40;
    Scanner teclado = new Scanner(System.in);

    System.out.println("Digite sua idade:");
       idade = teclado.nextInt();

        teclado.nextLine();
   
    System.out.println("Você é estudante? (Sim,Não):");
       estudante = teclado.nextLine();

    if (idade >= 60 || estudante.equals("sim")){ 
        valorEntrada = 20;

    }

    System.out.println("Valor do ingresso: " + valorEntrada);
    teclado.close();
}

}
