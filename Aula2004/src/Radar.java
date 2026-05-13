import java.util.Scanner;

public class Radar {
    public static void main(String[] args) throws Exception {
    
    int velocidade;

    Scanner teclado = new Scanner(System.in);


    System.out.println("Digite a velocidade do carro:");
       velocidade = teclado.nextInt();

    if (velocidade > 80 ) {
        System.out.println("Multado!, Você excedeu o limite");
        
    }else {
            System.out.println("Velocidade dentro do limite. Boa Viagem!");
       }

}
}