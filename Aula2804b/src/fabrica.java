import java.util.Scanner;

public class fabrica {
    public static void main(String[] args) {
        
        String resposta;
        int aprovadas = 0;
        int reprovadas = 0;
        
        Scanner teclado = new Scanner(System.in);

        for (int i =  1 ; i <= 10; i ++){
            System.out.println("A peça passou no teste?: (sim/ nao)");
            resposta = teclado.nextLine();

         if (resposta.equals("sim)")) {
            aprovadas = aprovadas + 1;

       
        }else if (resposta.equals("nao")){
            reprovadas = reprovadas + 1;

        }
        System.out.println("N peças aprovadas: " + aprovadas);
        System.out.println("N peças reprovadas: " + reprovadas);
        teclado.close();

        }
    }
}
