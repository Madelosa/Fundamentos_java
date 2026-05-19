import java.util.Scanner;

public class cartao {
    public static void main(String[] args) {
        double saldo = 100.0;
        String statusCartao = "ativo";

        Scanner teclado = new Scanner(System.in);
        System.out.println("Digite seu saldo: ");
            saldo = teclado.nextDouble();
        teclado.nextLine();

        System.out.println("Digite o Status do Cartão");
            statusCartao = teclado.nextLine();

        if (saldo >= 100 && statusCartao.equals("ativo")) {
            System.out.println("Compra concluida");
        }else if (saldo >= 100 && statusCartao.equals("Inativo")){
            System.out.println("Ligue para o banco!");
        }else {
            System.out.println("Compra negada!");
        }
         {          
        }
    }
}
