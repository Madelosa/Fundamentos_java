
import java.util.Arrays;
import java.util.Scanner;
public class preco {
    public static void main(String[] args) {
        double[] precos = {50.0, 20.2, 30.8, 40.5, 80.2};
        Scanner teclado = new Scanner(System.in);
       
        System.out.println("Digite o numero  que deseja buscar:");
        double preco = teclado.nextDouble();

        Arrays.sort(precos);
        int posicao = Arrays.binarySearch(precos, preco);
       
        System.out.println(posicao);
    }        
    }

