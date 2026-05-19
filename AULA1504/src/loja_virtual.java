import java.util.Scanner;

public class loja_virtual {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int valorCompra;
        String cupomDesconto;
        

        //pregunte o valor da compra//
        System.out.println("Quanto é o valor da compra? :");
        valorCompra = teclado.nextInt();
        //limpar teclado//
        teclado.nextLine();
        //pregunte se tem cupom//
        System.out.println("Tem cupom Promo20? :");
        cupomDesconto = teclado.nextLine();

        if (valorCompra >= 200 || cupomDesconto.equals("sim")) {
            System.out.println("Aplique 20% de Desconto");
        }else if (valorCompra >= 100) {
            System.out.println("Aplique 10% de Desconto");   
        }else{
            System.out.println("0 Desconto");
        }
    }
}
